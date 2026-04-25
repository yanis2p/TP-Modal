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
    
    public void add(int position, T obj ) {
    	if(position < 0 || position > taille)
    		return;
    	
    	Cellule<T> temp = debut;
    	
    	for( int i = 0; i < position ; i++) {
    		temp = temp.suivante;
    	}
    	
    	temp.chaineSuivante(obj);
    	taille++;
    }
    
    public T get(int position) {
    	
    	if(position < 0 || position >= taille)
    		return null;
    	
    	Cellule<T> temp = debut.suivante;
    	
    	for(int i = 0; i < position; i++) {
    		
    		temp = temp.suivante;
    		
    	}
    	
    	return temp.contenu;
    	
    }
    
    public void set(int position, T obj) {
    	
    	if(position < 0 || position >= taille)
    		return;
    	
    	Cellule<T> temp = debut.suivante;
    	
    	for(int i = 0; i < position; i++) {
    		
    		temp = temp.suivante;
    		
    	}
    	
    	temp.contenu = obj;
    }
    
    public T remove(int position){
    	
    	if(position < 0 || position >= taille)
    		return null;
    	
    	Cellule<T> temp = debut.suivante;
    	
    	for( int i = 0; i < position; i++) {
    		
    		temp = temp.suivante;
    		
    	}
    	
    	T val = temp.supprime();
    	taille--;
    	
    	return val;
    }
    
    public int indexOf(T obj) {
    	
    	Cellule<T> temp = this.debut;
    	int position = -1;
    	
    	while(temp.suivante != fin) {
    		
    		temp = temp.suivante;
    		position++;
    		
    		if(temp.contenu.equals(obj))
    			return position;
    	}
    	
    	return -1;
    }
    
    public int lastIndexOf(T obj) {
    	
    	Cellule<T> temp = this.debut;
    	int position = -1;
    	int occurence = -1;
    	
    	while(temp.suivante != fin) {
    		
    		temp = temp.suivante;
    		position++;
    		
    		if(temp.contenu != null && temp.contenu.equals(obj))
    			occurence = position;
    	}
    	
    	return occurence;
    	
    }
    
    public boolean contains(T obj) {
    	
    	Cellule<T> temp = this.debut;
    	
		while(temp.suivante != fin) {
		    		
			temp = temp.suivante;
			
			if(temp.contenu != null && temp.contenu.equals(obj))
				return true;
		}
		
		return false;
    }
}
