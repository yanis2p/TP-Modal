package TP3;

public class ListeChainee<T> {

    private Cellule<T> debut;
    private Cellule<T> fin;
    private int taille;
    
    public ListeChainee() {
        debut = new Cellule<>(null);
        fin = new Cellule<>(null);

        debut.suivante = fin;
        fin.precedente = debut;

        taille = 0;
    }
    
    public int size() {
        return taille;
    }
    
    public boolean isEmpty() {
        return taille == 0;
    }
    
    public void addFirst(T obj) {
        debut.chaineSuivante(obj);
        taille++;
    }
    
    public void addLast(T obj) {
        fin.chainePrecedente(obj);
        taille++;
    }
    
    public T getFirst() {
        if (isEmpty())
            return null;

        return debut.suivante.contenu;
    }
    
    public T getLast() {
        if (isEmpty())
            return null;

        return fin.precedente.contenu;
    }
    
    public T removeFirst() {

        if (isEmpty())
            return null;

        T val = debut.suivante.supprime();
        taille--;

        return val;
    }
    
    public T removeLast() {

        if (isEmpty())
            return null;

        T val = fin.precedente.supprime();
        taille--;

        return val;
    }
}
