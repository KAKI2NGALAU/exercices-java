package poo1_abstrait_class_animals;

public class Chat extends Felin implements ChatBotte {
	
	public Chat () {
		
	}
	
	public Chat (String couleur, int poids) {
		
		this.couleur = couleur;
		this.poids = poids;
		
	}
	
	void crier () {
		
		System.out.println("Je miaule sur les toits.");
	}
	
	public void griffer () {
		
		System.out.println("J'adore griffer partout dans la maison.");
		
	}
	
	public void voir () {
		
		System.out.println("Je vois mieux la nuit.");
		
	}
	
	public void dormir () {
		
		System.out.println("Je dors pendant la majeure partie de la journée.");
		
	}

}
