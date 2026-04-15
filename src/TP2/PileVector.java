package TP2;

import java.util.Vector;

public class PileVector implements Pile {

    private Vector<Object> vect;

    public PileVector() {
        vect = new Vector<>();
    }

    public void Empiler(Object element) {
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

    public Object Sommet() throws PileVideErreur {
        if (vect.isEmpty()) {
            throw new PileVideErreur();
        }
        return vect.get(vect.size() - 1);
    }
}