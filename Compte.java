package exercie3;
public class Compte {
    protected double solde;
    public Compte(double soldeinitial ) {
        this.solde = soldeinitial;
    }
    public void deposer(double montant) {
        solde += montant;
        System.out.println("Dépôt de " + montant + " effectué.");
    }
    public void retirer(double montant) {
        if (solde >= montant) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " effectué.");
        } else {
            System.out.println("Solde insuffisant !");
        }
    }
    public void consulterSolde() {
        System.out.println("Solde actuel : " + solde + " DH");
    }
    public void afficher() {
        System.out.println("Type : Compte Standard | Solde : " + solde + " DH");
    }
}