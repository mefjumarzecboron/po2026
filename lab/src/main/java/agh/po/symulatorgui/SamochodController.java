package agh.po.symulatorgui;

import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.SkrzyniaBiegow.BrakSprzeglaException;
import agh.po.symulator.Sprzeglo;
import javafx.animation.AnimationTimer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

public class SamochodController {

    @FXML private TextField txtCarModel;
    @FXML private TextField txtPlate;
    @FXML private TextField txtVelocity;

    @FXML private Button btnIgnitionOn;
    @FXML private Button btnIgnitionOff;

    @FXML private TextField txtEngineSpec;
    @FXML private TextField txtRpmValue;
    @FXML private TextField txtGearboxSpec;
    @FXML private TextField txtCurrentGear;

    @FXML private Button btnRevUp;
    @FXML private Button btnRevDown;
    @FXML private Button btnShiftUp;
    @FXML private Button btnShiftDown;

    @FXML private TextField txtClutchSpec;
    @FXML private TextField txtClutchStatus;

    @FXML private Button btnClutchIn;
    @FXML private Button btnClutchOut;

    @FXML private ComboBox<Samochod> cmbVehicles;
    @FXML private Button btnAddVehicle;
    @FXML private Button btnDeleteVehicle;

    @FXML private Pane trackCanvas;
    @FXML private ImageView vehicleSprite;

    private Samochod samochod;
    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Pozycja cel;
    private long lastNanoTime = 0;

    @FXML
    public void initialize() {
        Sprzeglo s1 = new Sprzeglo("Valeo", "HD-100");
        SkrzyniaBiegow sb1 = new SkrzyniaBiegow("Getrag", "M6-Sport", 6, s1);
        Silnik sil1 = new Silnik("Fiat", "1.4 T-Jet");
        Samochod auto1 = new Samochod("KR 12345", "Fiat Bravo", sil1, sb1, new Pozycja(30, 40));

        Sprzeglo s2 = new Sprzeglo("Sachs", "Performance");
        SkrzyniaBiegow sb2 = new SkrzyniaBiegow("ZF", "S6-53", 6, s2);
        Silnik sil2 = new Silnik("Audi", "2.0 TFSI");
        Samochod auto2 = new Samochod("KR 67890", "Audi A4", sil2, sb2, new Pozycja(120, 90));

        samochody.addAll(auto1, auto2);
        cmbVehicles.setItems(samochody);

        cmbVehicles.setOnAction(event -> {
            samochod = cmbVehicles.getSelectionModel().getSelectedItem();
            cel = null;
            refresh();
        });

        trackCanvas.setOnMouseClicked(this::onTrackClicked);

        if (!samochody.isEmpty()) {
            cmbVehicles.getSelectionModel().selectFirst();
            samochod = cmbVehicles.getSelectionModel().getSelectedItem();
        }

        startLoop();
        refresh();
    }

    private void startLoop() {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (lastNanoTime == 0) {
                    lastNanoTime = now;
                    return;
                }
                double dt = (now - lastNanoTime) / 1_000_000_000.0;
                lastNanoTime = now;

                if (samochod != null && cel != null && samochod.wlaczony) {
                    double predkosc = getPredkosc(samochod);
                    double pixelsPerSec = predkosc * 2.5;

                    if (pixelsPerSec > 0) {
                        Pozycja akt = samochod.getAktPozycja();
                        double dx = cel.getX() - akt.getX();
                        double dy = cel.getY() - akt.getY();
                        double dystans = Math.hypot(dx, dy);
                        double krok = pixelsPerSec * dt;

                        if (dystans <= krok || dystans < 1.0) {
                            akt.aktualizujPozycje(dx, dy);
                            cel = null;
                        } else {
                            akt.aktualizujPozycje((dx / dystans) * krok, (dy / dystans) * krok);
                        }
                        refresh();
                    }
                }
            }
        };
        timer.start();
    }

    private double getPredkosc(Samochod auto) {
        if (!auto.wlaczony) {
            return 0.0;
        }
        int bieg = auto.skrzynia.getAktBieg();
        double rpm = auto.silnik.getObroty();
        return rpm * 0.02 * bieg;
    }

    private void onTrackClicked(MouseEvent event) {
        if (samochod == null) return;
        double targetX = event.getX() - vehicleSprite.getFitWidth() / 2.0;
        double targetY = event.getY() - vehicleSprite.getFitHeight() / 2.0;
        cel = new Pozycja(Math.max(0, targetX), Math.max(0, targetY));
    }

    @FXML
    private void onIgnitionOn() {
        if (samochod == null) return;
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onIgnitionOff() {
        if (samochod == null) return;
        samochod.wylacz();
        cel = null;
        refresh();
    }

    @FXML
    private void onShiftUp() {
        if (samochod == null) return;
        try {
            samochod.skrzynia.zwiekszBieg();
        } catch (BrakSprzeglaException e) {
            showErrorAlert("Błąd zmiany biegu", e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onShiftDown() {
        if (samochod == null) return;
        try {
            samochod.skrzynia.zmniejszBieg();
        } catch (BrakSprzeglaException e) {
            showErrorAlert("Błąd zmiany biegu", e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onRevUp() {
        if (samochod == null) return;
        if (samochod.wlaczony) {
            samochod.silnik.zwiekszObroty();
        }
        refresh();
    }

    @FXML
    private void onRevDown() {
        if (samochod == null) return;
        if (samochod.wlaczony) {
            samochod.silnik.zmniejszObroty();
        }
        refresh();
    }

    @FXML
    private void onClutchIn() {
        if (samochod == null) return;
        samochod.skrzynia.getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onClutchOut() {
        if (samochod == null) return;
        samochod.skrzynia.getSprzeglo().zwolnij();
        refresh();
    }

    @FXML
    private void onAddVehicle() {
    }

    @FXML
    private void onDeleteVehicle() {
        Samochod wybrany = cmbVehicles.getSelectionModel().getSelectedItem();
        if (wybrany == null) return;

        samochody.remove(wybrany);
        cel = null;
        if (!samochody.isEmpty()) {
            cmbVehicles.getSelectionModel().selectFirst();
            samochod = cmbVehicles.getSelectionModel().getSelectedItem();
        } else {
            cmbVehicles.getSelectionModel().clearSelection();
            samochod = null;
        }
        refresh();
    }

    private void refresh() {
        if (samochod == null) {
            txtCarModel.setText("");
            txtPlate.setText("");
            txtVelocity.setText("");
            txtEngineSpec.setText("");
            txtRpmValue.setText("");
            txtGearboxSpec.setText("");
            txtCurrentGear.setText("");
            txtClutchSpec.setText("");
            txtClutchStatus.setText("");
            vehicleSprite.setVisible(false);
            return;
        }

        vehicleSprite.setVisible(true);

        txtCarModel.setText(samochod.model);
        txtPlate.setText(samochod.nrRejest);

        double predkosc = getPredkosc(samochod);
        txtVelocity.setText(String.format("%.1f km/h", predkosc));

        Silnik silnik = samochod.silnik;
        txtEngineSpec.setText(silnik.getProducent() + " " + silnik.getModel());
        txtRpmValue.setText(String.valueOf(silnik.getObroty()));

        SkrzyniaBiegow skrzynia = samochod.skrzynia;
        txtGearboxSpec.setText(skrzynia.getProducent() + " " + skrzynia.getModel());
        txtCurrentGear.setText(String.valueOf(skrzynia.getAktBieg()));

        Sprzeglo sprzeglo = skrzynia.getSprzeglo();
        txtClutchSpec.setText(sprzeglo.getProducent() + " " + sprzeglo.getModel());
        txtClutchStatus.setText(sprzeglo.getstanSprzegla() ? "Wciśnięte" : "Zwolnione");

        vehicleSprite.setTranslateX(samochod.getAktPozycja().getX());
        vehicleSprite.setTranslateY(samochod.getAktPozycja().getY());
    }

    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
