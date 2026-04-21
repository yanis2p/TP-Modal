package TP5;

import java.util.*;

public class Annuaire<T> {
    private Map<String, Fiche<T>> table = new HashMap<>();

    public void ajouter(Fiche<T> f) {
        table.put(f.getNom(), f);
    }

    
}