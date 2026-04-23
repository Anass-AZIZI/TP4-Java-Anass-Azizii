package exercie3;
public class CompteEpargne extends Compte {
    private double tauxInteret = 0.03; 

    public CompteEpargne(double solde) {
        super(solde);
    }
    public void calculerInterets() {
        double interets = solde * tauxInteret;
        System.out.println("Intérêts calculés : " + interets + " DH");
    }

    public void ajouterInterets() {
        solde += (solde * tauxInteret);
        System.out.println("Intérêts ajoutés au solde.");
    }
    public void afficher() {
        System.out.println("Type : Compte Épargne | Solde : " + solde + " DH | Taux : " + (tauxInteret * 100) + "%");
    }
}
