package tp5;

public class AbonnementVideo extends Abonnement implements Reducible {
	public boolean optionHD;
	public boolean option4K;
	public AbonnementVideo(boolean optionHD, boolean option4K, String nom, double prixBase, int nbProfils) {
		super(nom, prixBase, nbProfils);
		this.optionHD = optionHD;
		this.option4K = option4K;
	}
	public double calculerCoutMensuel() {
		double coutTotal = getPrixBase();
		if (optionHD) {coutTotal += 10;} else if(option4K) {coutTotal += 20;}
		return coutTotal;
	}
	public int calculerScoreSatisfaction() {
		int score = 60;
		if (optionHD) {score += 10;} else if(option4K) {score += 20;}
		if (getNbProfils() >= 4) {score += 10;} 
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
