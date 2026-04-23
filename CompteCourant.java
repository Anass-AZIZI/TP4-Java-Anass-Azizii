package exercie3;
public class CompteCourant extends Compte {
    private double decouvertAutorise;

    public CompteCourant(double solde, double decouvert) {
        super(solde);
        this.decouvertAutorise = decouvert;
    }
    public void autoriserDecouvert() {
        System.out.println("Découvert autorisé à : " + decouvertAutorise + " DH");
    }
    public void calculerFrais() {
        double frais = 25.0; 
        solde -= frais;
        System.out.println("Frais bancaires appliqués : " + frais + " DH");
    }
    public void afficher() {
        System.out.println("Type : Compte Courant | Solde : " + solde + " DH | Découvert : " + decouvertAutorise);
    }
}
