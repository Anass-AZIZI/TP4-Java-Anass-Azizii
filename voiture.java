package exerice2;
public class voiture extends vehicule {
    int nbPortes;
    String carburant;
    public voiture(String marque, int nbPortes, String carburant) {
        super(marque); 
        this.nbPortes = nbPortes;
        this.carburant = carburant;
        System.out.println("Constructeur Voiture finalisé.");
    }

    public void afficherDetails() {
        afficherMarque();
        System.out.println("Portes : " + nbPortes + " | Carburant : " + carburant);
    }

    public void klaxonner() {
        System.out.println("La voiture klaxonne : piiiiiiip !");
    }
}
