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
public static void main(String[]args){
        Silnik silnik = new Silnik("Fiat", "Punto");
        Sprzeglo sprzeglo = new Sprzeglo("Valeo","S4");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("S","25",6, sprzeglo);
        Pozycja pozycja = new Pozycja();
        Samochod samochod = new Samochod(silnik,skrzynia,pozycja);
        samochod.wlacz();
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zmniejszBieg();
        sprzeglo.zwolnij();

        pozycja.aktualizujPozycje(10,5);
        System.out.println("silnik: "+ silnik.getProducent()+" "+silnik.getObroty());
        System.out.println("bieg: "+skrzynia.getAktBieg());
        System.out.println("sprzeglo wcisniete: "+ sprzeglo.getstanSprzegla());
        System.out.println("pozycja: "+pozycja.aktualizujPozycje());
        samochod.wylacz();;
}
}








