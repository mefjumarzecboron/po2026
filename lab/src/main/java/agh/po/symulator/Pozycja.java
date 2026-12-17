package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja() {
        this(0, 0);
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public void przemiesc(double dt, double v, Pozycja cel) {
        if (cel == null || dt <= 0 || v <= 0) {
            return;
        }

        double odleglosc = Math.hypot(cel.x - this.x, cel.y - this.y);

        if (odleglosc == 0) {
            return;
        }

        double krok = v * dt;
        if (krok >= odleglosc) {
            this.x = cel.x;
            this.y = cel.y;
            return;
        }

        double dx = krok * (cel.x - this.x) / odleglosc;
        double dy = krok * (cel.y - this.y) / odleglosc;

        this.x += dx;
        this.y += dy;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public String getPozycja() {
        return "(" + x + ", " + y + ")";
    }
}
