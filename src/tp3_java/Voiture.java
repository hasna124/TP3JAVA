package tp3_java;

public class Voiture extends Vehicule{
	protected String matricule;
	protected String marque;
	private int nbPortes;
	
	public Voiture(String matricule,String marque,int nbPortes) {
		super(matricule,marque);
	     this.nbPortes=nbPortes;
	}
	public void stationner() {
		System.out.println("La voiture se gare dans une place standard .");
	}
	public void afficher() {
		super.afficher();
		System.out.println("Le nombres de portes est:"+nbPortes);
		
	}
	
}
