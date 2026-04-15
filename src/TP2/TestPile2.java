package TP2;

import java.util.Scanner;

public class TestPile2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PileTableau<String> p = new PileTableau<>(5);

        try {

            System.out.println("Combien d'elements voulez-vous empiler ?");
            int n = sc.nextInt();

            for(int i = 0; i < n; i++) {
                System.out.println("Entrez un element : ");
                String element = sc.next();
                p.Empiler(element);
            }

            System.out.println("Sommet actuel : " + p.Sommet());

        } 
        catch (PilePleineErreur e) {
            System.out.println("Erreur : pile pleine !");
        } 
        catch (PileVideErreur e) {
            System.out.println("Erreur : pile vide !");
        }

        sc.close();
    }
}