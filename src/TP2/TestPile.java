package TP2;

public class TestPile {

	public static void main(String[] args) {

		PileTableau<String> p = new PileTableau(5);

		try {

			p.Empiler("Bonjour");
			p.Empiler("Bonsoir");
			

			System.out.println("Sommet : " + p.Sommet());

			p.Depiler();

			System.out.println("Sommet après dépiler : " + p.Sommet());

		} 
		catch (PilePleineErreur e) {
			System.out.println(e.getMessage());
		} 
		catch (PileVideErreur e) {
			System.out.println(e.getMessage());
		}

	}
}