package tp5;

public abstract class Abonnement {
	private String nom;
	private double prixBase;
	private int nbProfils;
	
	public Abonnement(String nom, double prixBase, int nbProfils) {
		this.nom = nom;
		this.nbProfils = nbProfils;
		if (prixBase <= 0) {this.prixBase = 0.0;} else {this.prixBase = prixBase;}
		if (nbProfils <= 0) {this.nbProfils = 1;}	
	}
	public String getNom() {return nom;}
	
    public double getPrixBase() {return prixBase;}
    public void setPrixBase(double prixBase) {this.prixBase = 0.0;}
    
    public int getNbProfils() {return nbProfils;}	
    public void setNbProfils(int nbProfils) {this.nbProfils = 1;}
    
    public void estPartageFamilial() {if(nbProfils >= 3) {System.out.println("Vrai");}}

    public void afficherInfos() {
    	System.out.println("Nom : " +nom);
    	System.out.println("Prix de Base : " +prixBase);
    	System.out.println("Nombre de Profils : " +nbProfils);
    	estPartageFamilial();
    }
    abstract double calculerCoutMensuel();
    abstract int calculerScoreSatisfaction();
}
