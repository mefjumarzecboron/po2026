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
        skrzynia.zeruj();
    }

    public static void main(String[] args) {
        Silnik silnik = new Silnik("BMW", "2.0d");
        Sprzeglo sprzeglo = new Sprzeglo("Valeo", "S6");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        Pozycja pozycja = new Pozycja();

        Samochod samochod = new Samochod("KR 105BM", "Seria 3", silnik, skrzynia, pozycja);

        samochod.wlacz();

        try {
            sprzeglo.wcisnij();
            skrzynia.zwiekszBieg();
            skrzynia.zwiekszBieg();
            skrzynia.zmniejszBieg();
            sprzeglo.zwolnij();

            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println("blad: " + e.getMessage());
        }

        Pozycja cel = new Pozycja(10, 5);
        pozycja.przemiesc(0.1, 20, cel);
        System.out.println(pozycja.getPozycja());

        System.out.println("samochod: " + samochod.model + " (" + samochod.nrRejest + "), wlaczony: " + samochod.wlaczony);
        System.out.println("silnik: " + silnik.getProducent() + " " + silnik.getModel() + " " + silnik.getObroty());
        System.out.println("bieg: " + skrzynia.getAktBieg());
        System.out.println("sprzeglo wcisniete: " + sprzeglo.getstanSprzegla());
        System.out.println("pozycja: " + pozycja.getPozycja());

        samochod.wylacz();
    }
}