package tp5;

public class AbonnementMusique extends Abonnement implements Reducible {
	public int nbPlaylists;
	public boolean optionOffline;
	public AbonnementMusique(int nbPlaylists, boolean optionOffline, String nom, double prixBase, int nbProfils) {
		super(nom, prixBase, nbProfils);
		this.nbPlaylists = nbPlaylists;
		this.optionOffline = optionOffline;
	}
	public double calculerCoutMensuel() {
		double coutTotal = getPrixBase();
		if (optionOffline) {coutTotal += 15;} 
		return coutTotal;
	}
	public int calculerScoreSatisfaction() {
		int score = 50;
		if (nbPlaylists > 20 || optionOffline) {score += 20;} 
		if (getNbProfils() > 1) {score += 10;} 
		if (score > 100) {score = 100;}
		return score;
	}
	public boolean estEligibleReduction(double pourcentage) {
		return pourcentage <= 30;
	}
	public double appliquerReduction(double pourcentage) {
		if(estEligibleReduction(pourcentage)) {
			double prix = calculerCoutMensuel();
			return prix - (prix * pourcentage * 0.01);
		}
		return calculerCoutMensuel();
	}
	

}
