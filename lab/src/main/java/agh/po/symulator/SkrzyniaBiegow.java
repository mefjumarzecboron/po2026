package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;
    private Sprzeglo sprzeglo;
    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0;
    }

    public void zwiekszBieg() {
        if (!sprzeglo.getstanSprzegla()) {
            System.out.println("Wcisnij sprzeglo przed zmiana biegu.");
            return;
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            System.out.println("Aktualny bieg: " + aktualnyBieg);
        }
    }
{
    aktualnyBieg =0;
    System.out.println("bieg="+aktualnyBieg);
}

    public void zmniejszBieg() {
        if (!sprzeglo.getstanSprzegla()) {
            System.out.println("Wcisnij sprzeglo przed zmiana biegu.");
            return;
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
            System.out.println("bieg= " + aktualnyBieg);
        }
    }
    public void zeruj(){
            aktualnyBieg=0;
            System.out.println("bieg="+ aktualnyBieg);
    }
    public int getAktBieg() {
        return aktualnyBieg;
    }
}
