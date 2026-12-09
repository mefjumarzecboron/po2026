package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void przeniesBezCelu() {
        Pozycja p = new Pozycja(3, -2);
        p.przenies(0.5, 7, null);
        assertEquals(3.0, p.getX(), 0.0001);
        assertEquals(-2.0, p.getY(), 0.0001);
    }

    @Test
    public void przeniesZerowyCzas() {
        Pozycja p = new Pozycja(-4, 1.5);
        p.przenies(0, 15, new Pozycja(20, 8));
        assertEquals(-4.0, p.getX(), 0.0001);
        assertEquals(1.5, p.getY(), 0.0001);
    }

    @Test
    public void przeniesUjemnaPredkosc() {
        Pozycja p = new Pozycja(2.5, 6);
        p.przenies(0.25, -3, new Pozycja(-9, 4));
        assertEquals(2.5, p.getX(), 0.0001);
        assertEquals(6.0, p.getY(), 0.0001);
    }
}