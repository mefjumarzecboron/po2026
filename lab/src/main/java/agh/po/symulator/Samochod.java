package agh.po.symulator;

public class Samochod {
    public boolean wlaczony;
    public String nrRejest;
    public String model;
    public Silnik silnik;
    public SkrzyniaBiegow skrzynia;
    public Pozycja pozycja;

    public Samochod(String nrRejest, String model, Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
    }

    public void wlacz() {
        wlaczony = true;
        silnik.uruchom();
    }

    public void wylacz() {
        wlaczony = false;
        silnik.zatrzymaj();
    }

    public void jedzDo(Pozycja cel) {
        if (wlaczony) {
            pozycja.aktualizujPozycje(cel.getX() - pozycja.getX(), cel.getY() - pozycja.getY());
        }
    }

    public Pozycja getAktPozycja() {
        return pozycja;
    }

    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }
}
