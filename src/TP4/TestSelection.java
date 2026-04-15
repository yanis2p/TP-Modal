package TP4;

import java.util.*;

public class TestSelection {

    public static <T> Collection<T> selection(Collection<T> source, CritereSelection<T> critere) {

        Collection<T> resultat = new Vector<T>();

        Iterator<T> it = source.iterator();

        while (it.hasNext()) {

            T x = it.next();

            if (critere.ok(x)) {
                resultat.add(x);
            }
        }

        return resultat;
    }

    public static void main(String[] args) {

        List<Integer> liste = new Vector<Integer>();

        for (int i = 0; i <= 100; i++) {
            liste.add(i);
        }

        CritereSelection<Integer> multiple3 = new CritereSelection<Integer>() {

            public boolean ok(Integer x) {
                return x % 3 == 0;
            }
        };

        Collection<Integer> resultat = selection(liste, multiple3);

        System.out.println("Multiples de 3 : " + resultat);
    }
}