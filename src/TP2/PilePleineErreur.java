package TP2;

public class PilePleineErreur extends Exception {

    public PilePleineErreur() {
        super("Erreur : la pile est pleine !");
    }
}