package TP5;

import java.io.Serializable;

public class Fiche<T> implements Serializable {
    private String nom;
    private T numero;
    private T adresse;

    public Fiche(String nom, T numero, T adresse) {
        this.nom = nom;
        this.numero = numero;
        this.adresse = adresse;
    }

    public String getNom() {
        return nom;
    }

    public T getNumero() {
        return numero;
    }

    public T getAdresse() {
        return adresse;
    }

    public String toString() {
        return nom + " | " + numero + " | " + adresse;
    }
}