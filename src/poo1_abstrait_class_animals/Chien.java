package poo1_abstrait_class_animals;

public class Chien extends Canin implements Tintin {
	
	public Chien () {
		
	}
	
	public Chien (String couleur, int poids) {
		
		this.couleur = couleur;
		this.poids = poids;
		
	}
	
	void crier () {
		
		System.out.println("J'aboie à tout moment.");
		
	}
	
	public void faireCalin () {
		
		System.out.println("Je fais des gros câlins :) ");
		
	}
	
	public void faireLeBeau () {
		
		System.out.println("Je sais faire le beau.");
		
	}
	
	public void faireDesLechouilles () {
		
		System.out.println("Je fais des grosses Lechouilles.");
		
	}

}
