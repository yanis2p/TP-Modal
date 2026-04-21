package TP4;

import java.util.LinkedList;

public class ListeTransformableComposition<T> {

    private LinkedList<T> liste;

    public ListeTransformableComposition() {
        liste = new LinkedList<>();
    }

    public void addLast(T x) {
        liste.addLast(x);
    }

    public ListeTransformableComposition<T> transforme(Transformation<T> f) {

        ListeTransformableComposition<T> nouvelleListe =
                new ListeTransformableComposition<>();

        for (T x : liste) {
            nouvelleListe.addLast(f.transfo(x));
        }

        return nouvelleListe;
    }

    @Override
    public String toString() {
        return liste.toString();
    }
}