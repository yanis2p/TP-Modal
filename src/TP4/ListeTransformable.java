package TP4;

import java.util.LinkedList;

public class ListeTransformable<T> extends LinkedList<T> {

    public ListeTransformable<T> transforme(Transformation<T> f) {

        ListeTransformable<T> nouvelleListe = new ListeTransformable<>();

        for (T x : this) {
            nouvelleListe.add(f.transfo(x));
        }

        return nouvelleListe;
    }
}