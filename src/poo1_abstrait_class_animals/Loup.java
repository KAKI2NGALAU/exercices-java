package poo1_abstrait_class_animals;

public class Loup extends Canin {
	
	public Loup () {
		
	}
	
	public Loup (String couleur, int poids) {
		
		this.couleur = couleur;
		this.poids = poids;
		
	}
	
	void crier () {
		
		System.out.println("Les soirs de pleine Lune, j'hurle en faisant Ouhouh !");
		
	}

}
