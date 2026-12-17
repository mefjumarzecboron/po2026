package agh.po.symulator;

import agh.po.symulator.SkrzyniaBiegow.BrakSprzeglaException;
import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread {
    public boolean wlaczony;
    public String nrRejest;
    public String model;
    public Silnik silnik;
    public SkrzyniaBiegow skrzynia;
    public Pozycja pozycja;

    private volatile Pozycja cel;
    private final List<SamochodListener> listeners = new ArrayList<>();

    public Samochod(String nrRejest, String model, Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;

        setDaemon(true);
        start();
    }

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    protected void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public double getPredkosc() {
        if (!wlaczony || skrzynia.getSprzeglo().getstanSprzegla()) {
            return 0.0;
        }
        return silnik.getObroty() * 0.02 * skrzynia.getAktBieg();
    }

    public void wlacz() {
        wlaczony = true;
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        wlaczony = false;
        silnik.zatrzymaj();
        notifyListeners();
    }

    public void zwiekszBieg() throws BrakSprzeglaException {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws BrakSprzeglaException {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty() {
        if (wlaczony) {
            silnik.zwiekszObroty();
            notifyListeners();
        }
    }

    public void zmniejszObroty() {
        if (wlaczony) {
            silnik.zmniejszObroty();
            notifyListeners();
        }
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
        notifyListeners();
    }

    public Pozycja getAktPozycja() {
        return pozycja;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null) {
                pozycja.przemiesc(dt, getPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }
}
