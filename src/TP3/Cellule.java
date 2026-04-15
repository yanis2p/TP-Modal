package TP3;

public class Cellule<T> {

    T contenu;
    Cellule<T> precedente;
    Cellule<T> suivante;

    public Cellule(T contenu) {
        this.contenu = contenu;
        this.precedente = null;
        this.suivante = null;
    }

    public void chaineSuivante(T obj) {
        Cellule<T> nouvelle = new Cellule<>(obj);
        nouvelle.suivante = this.suivante;
        nouvelle.precedente = this;

        if (this.suivante != null) {
            this.suivante.precedente = nouvelle;
        }

        this.suivante = nouvelle;
    }

    public void chainePrecedente(T obj) {
        Cellule<T> nouvelle = new Cellule<>(obj);
        nouvelle.precedente = this.precedente;
        nouvelle.suivante = this;

        if (this.precedente != null) {
            this.precedente.suivante = nouvelle;
        }

        this.precedente = nouvelle;
    }

    public T supprime() {
        T resultat = this.contenu;

        if (this.precedente != null) {
            this.precedente.suivante = this.suivante;
        }

        if (this.suivante != null) {
            this.suivante.precedente = this.precedente;
        }

        return resultat;
    }
}