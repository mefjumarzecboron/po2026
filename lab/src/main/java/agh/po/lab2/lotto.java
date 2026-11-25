package agh.po.lab2;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class lotto {
    public static void main(String[] args) {
        ArrayList<Integer> t = new ArrayList<>(List.of(3, 11, 19, 27, 35, 44));

        long start = System.currentTimeMillis();
        long n = 0;
        Random r = new Random();

        while (true) {
            n++;
            ArrayList<Integer> d = new ArrayList<>();
            while (d.size() < 6) {
                int x = r.nextInt(49) + 1;
                if (!d.contains(x)) d.add(x);
            }
            if (n == 1) {
                System.out.println("Wylosowane liczby: " + d);
                ArrayList<Integer> trafione = new ArrayList<>(t);
                trafione.retainAll(d);
                System.out.println("Twoje typy: " + t);
                System.out.println("Liczba trafień: " + trafione.size());
            }
            if (d.containsAll(t)) break;
        }

        long time = System.currentTimeMillis() - start;
        System.out.println("Liczba losowań: " + n);
        System.out.println("Czas: " + time + " ms");
    }
}
