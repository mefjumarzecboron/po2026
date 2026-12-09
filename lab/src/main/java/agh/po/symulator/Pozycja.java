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

    public void aktualizujPozycje(double X, double Y) {
        this.x += X;
        this.y += Y;
    }

    public void przenies(double dt, double V, Pozycja cel) {
        if (cel == null || dt <= 0 || V <= 0) {
            return;
        }

        double dx = cel.x - x;
        double dy = cel.y - y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        double transport = V * dt;

        if (odleglosc <= transport) {
            this.x = cel.x;
            this.y = cel.y;
            return;
        }

        this.x += transport * dx / odleglosc;
        this.y += transport * dy / odleglosc;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public String GetPozycja() {
        return x + ", " + y;
    }
}