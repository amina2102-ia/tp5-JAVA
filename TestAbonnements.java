package tp5;

public class TestAbonnements {

	public static void main(String[] args) {
		Abonnement[] T = new Abonnement[3];
		T[0] = new AbonnementVideo(true, false, "Netflix", 120.00, 3);
		T[1] = new AbonnementMusique(5, true, "Spotify", 300.00, 1);
		T[2] = new AbonnementJeux(40, 30, "FiFa", 550.50, 4);
		for (int i=0; i<T.length;i++) {
			T[i].afficherInfos();
			T[i].calculerCoutMensuel();
			T[i].calculerScoreSatisfaction();
		}
		
		Reducible[] Tc = new Reducible[2];
		Tc[0] = new AbonnementVideo(false, true, "Shahid", 200.00, 4);
		Tc[1] = new AbonnementMusique(7, true, "Musique", 250.00, 2);
		for(int i = 0; i<Tc.length; i++) {
			System.out.println(Tc[i].appliquerReduction(20));
		}
		
		for(int i = 0; i<Tc.length; i++) {
			System.out.println(Tc[i].appliquerReduction(50));
		}
		
	}

}
