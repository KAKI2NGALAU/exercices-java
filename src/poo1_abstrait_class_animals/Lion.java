package poo1_abstrait_class_animals;

public class Lion extends Felin implements Scar  {
	
	public Lion () {
		
	}
	
	public Lion (String couleur, int poids) {
		
		this.couleur = couleur;
		this.poids = poids;
		
	}
	
	void crier () {
		
		System.out.println("Je rugis dans la Savane.");
		
	}
	
	public void faireLaChasse () {
		
		System.out.println("Je chasse mes proie.");
		
	}
	
	public void faireLaLoi () {
		
		System.out.println("Je fais la loi dans la Savane, je le Roi");
		
	}
	
	public void etreFeroce () {
		
		System.out.println("Je suis très féroce.");
		
	}
}
