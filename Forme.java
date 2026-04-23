package exercice6;

abstract class Forme {
    abstract double calculerSurface();
    abstract double calculerPerimetre();

    void afficherDescription() {
        System.out.println("Ceci est une forme géométrique.");
    }

    void comparerSurface(Forme f) {
        if (this.calculerSurface() > f.calculerSurface()) {
            System.out.println("La première forme est plus grande.");
        } else {
            System.out.println("La deuxième forme est plus grande ou égale.");
        }
    }
}

class Rectangle extends Forme {
    private double largeur;
    private double longueur;

    Rectangle(double largeur, double longueur) {
        this.largeur = largeur;
        this.longueur = longueur;
    }

    double calculerSurface() {
        return largeur * longueur;
    }
    double calculerPerimetre() {
        return 2 * (largeur + longueur);
    }

    boolean validerDimensions() {
        return largeur > 0 && longueur > 0;
    }
}
