package poo1_abstrait_class_animals;

public class Test_poo1_abstrait_class_animals {
	
	public static void main (String [] args) {
		
		Lion lion = new Lion ("Rouge et Noir", 120);
		
		System.out.println(
				"--------------------------------------------");
		
		lion.manger();
		lion.boire();
		lion.deplacement();
		lion.crier();
		
		Scar l = new Lion();
		
		l.etreFeroce();
		l.faireLaChasse();
		l.faireLaLoi();
		
		System.out.println(lion.toString());
		
		System.out.println(
				"--------------------------------------------");
		
		lion.etreFeroce();
		lion.faireLaChasse();
		lion.faireLaLoi();
	}

}
