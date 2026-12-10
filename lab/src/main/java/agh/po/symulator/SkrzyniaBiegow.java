package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private int iloscBiegow;
    private Sprzeglo sprzeglo;

    public static class BrakSprzeglaException extends Exception {
        public BrakSprzeglaException(String message) {
            super(message);
        }
    }

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0;
    }

    public void zwiekszBieg() throws BrakSprzeglaException {
        if (!sprzeglo.getstanSprzegla()) {
            throw new BrakSprzeglaException("Wciśnij sprzęgło przed zmianą biegu!");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            System.out.println("Aktualny bieg: " + aktualnyBieg);
        }
    }

    public void zmniejszBieg() throws BrakSprzeglaException {
        if (!sprzeglo.getstanSprzegla()) {
            throw new BrakSprzeglaException("Wciśnij sprzęgło przed zmianą biegu!");
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
            System.out.println("bieg= " + aktualnyBieg);
        }
    }

    public void zeruj() {
        aktualnyBieg = 0;
        System.out.println("bieg=" + aktualnyBieg);
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }
}