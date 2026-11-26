package poo1_abstrait_class_animals;

abstract class Animal {
	
	protected String couleur = "";
	protected int poids;
	
	public Animal () {
		
	}
	
	public Animal (String couleur, int poids) {
		
		this.couleur = couleur;
		this.poids = poids;
		
	}
	
	void boire () {
		
		System.out.println("Je bois de l'eau.");
	}
	
	void manger () {
		
		System.out.println("Je mange de la viande.");
	}
	
	abstract void deplacement ();
	
	abstract void crier ();
	
	public String toString() {
		
		String str =  "Je suis un objet de la " + this.getClass() + " de couleur " + this.couleur + " et je pèse " + this.poids + " Kg.";
		
		return str;
	}
}