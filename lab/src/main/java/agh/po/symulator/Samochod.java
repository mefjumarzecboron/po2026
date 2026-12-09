package agh.po.symulator;

public class Samochod {
    public Silnik silnik;
    public SkrzyniaBiegow skrzynia;
    public Pozycja pozycja;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
    }

    public void wlacz() {
        silnik.uruchom();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zeruj();
    }

    public static void main(String[] args) {
        Silnik silnik = new Silnik("Volkswagen", "1.9 TDI");
        Sprzeglo sprzeglo = new Sprzeglo("LuK", "RepSet");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        Pozycja pozycja = new Pozycja();
        Samochod samochod = new Samochod(silnik, skrzynia, pozycja);
        samochod.wlacz();
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zmniejszBieg();
        sprzeglo.zwolnij();

        pozycja.aktualizujPozycje(10, 5);
        System.out.println("silnik: " + silnik.getProducent() + " " + silnik.getObroty());
        System.out.println("bieg: " + skrzynia.getAktBieg());
        System.out.println("sprzeglo wcisniete: " + sprzeglo.getstanSprzegla());
        System.out.println("pozycja: " + pozycja.GetPozycja());
        samochod.wylacz();
    }
}