package TP2;

public class TestPile3 {

    public static void main(String[] args) {

        PileVector p = new PileVector();

        try {

            p.Empiler("Bonjour");
            p.Empiler(10);
            p.Empiler(3.14);

            System.out.println("Sommet : " + p.Sommet());

            p.Depiler();

            System.out.println("Sommet après dépiler : " + p.Sommet());

        } 
        catch (PileVideErreur e) {
            System.out.println(e.getMessage());
        }
    }
}