package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void przemiescNull() {
        Pozycja p = new Pozycja(2.0, -3.0);
        p.przemiesc(0.5, 15.0, null);
        assertEquals(2.0, p.getX(), 0.0001);
        assertEquals(-3.0, p.getY(), 0.0001);
    }

    @Test
    public void przemiescZero() {
        Pozycja p = new Pozycja(1.0, 4.0);
        p.przemiesc(0.0, 25.0, new Pozycja(12.0, 4.0));
        assertEquals(1.0, p.getX(), 0.0001);
        assertEquals(4.0, p.getY(), 0.0001);
    }

    @Test
    public void przemiescUjemne() {
        Pozycja p = new Pozycja(-5.0, 2.0);
        p.przemiesc(0.2, -12.0, new Pozycja(5.0, 2.0));
        assertEquals(-5.0, p.getX(), 0.0001);
        assertEquals(2.0, p.getY(), 0.0001);
    }
}