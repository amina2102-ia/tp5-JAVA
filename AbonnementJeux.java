package tp5;

public class AbonnementJeux extends Abonnement {
	public int nbJeuxInclus;
	public int heuresJeuParMois;
	
	public AbonnementJeux(int nbJeuxInclus, int heuresJeuParMois, String nom, double prixBase, int nbProfils) {
		super(nom, prixBase, nbProfils);
		this.nbJeuxInclus = nbJeuxInclus;
		this.heuresJeuParMois = heuresJeuParMois;
	}
	
	public double calculerCoutMensuel() {
		double coutTotal = getPrixBase();
		if (nbJeuxInclus > 50) {coutTotal += 25;} 
		if (heuresJeuParMois >= 40) {coutTotal += 15;} 
		return coutTotal;
	}
	
	public int calculerScoreSatisfaction() {
		int score = 40;
		if (nbJeuxInclus >= 30) {score += 20;} 
		if (heuresJeuParMois >= 20) {score += 20;} 
		if (getNbProfils() >= 2) {score += 10;}
		if (score > 100) {score = 100;}
		return score;
	}

}
