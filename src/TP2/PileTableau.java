package TP2;

public class PileTableau<T> implements Pile<T> {
	
	private int tailleMax = 1000;
	private int sommet = -1;
	private T[] tableau;
	
	public PileTableau(int tailleMax) {
		this.tailleMax = tailleMax;
		this.tableau = (T[]) new Object[tailleMax];
		this.sommet = -1;
	}
	
	public void Empiler(T element)  throws PilePleineErreur {
		if (sommet == tailleMax - 1) {
			throw new PilePleineErreur();
			/*System.out.println("Erreur : pile pleine !");
			System.exit(-1);*/
		}
		sommet++;
		tableau[sommet] = element;
	}
	
	public void Depiler() throws PileVideErreur {
		if(sommet == -1) {
			/*System.out.println("Erreur : la pile est vide!");
			System.exit(-1)*/
			throw new PileVideErreur();
		}
		sommet--;
	}
	
	public boolean IsPileVide() {
		return sommet == -1;
	}
	
	public T Sommet() throws PileVideErreur {
		if(sommet == -1) {
			/*System.out.println("Erreur : pile vide !");
			System.exit(-1);*/
			throw new PileVideErreur();
		}
		return tableau[sommet];
	}

}
