package TP2;

public interface Pile<T> {

    public void Empiler(T element) throws PilePleineErreur;

    public void Depiler() throws PileVideErreur;

    public boolean IsPileVide();

    public T Sommet() throws PileVideErreur;
}