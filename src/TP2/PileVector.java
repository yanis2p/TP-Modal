package TP2;

import java.util.Vector;

public class PileVector<T> implements Pile<T> {

    private Vector<T> vect;

    public PileVector() {
        vect = new Vector<T>();
    }

    public void Empiler(T element) {
        vect.add(element);
    }

    public void Depiler() throws PileVideErreur {
        if (vect.isEmpty()) {
            throw new PileVideErreur();
        }
        vect.remove(vect.size() - 1);
    }

    public boolean IsPileVide() {
        return vect.isEmpty();
    }

    public T Sommet() throws PileVideErreur {
        if (vect.isEmpty()) {
            throw new PileVideErreur();
        }
        return vect.get(vect.size() - 1);
    }
}