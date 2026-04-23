package exercice5;

class Figure {
    void dessiner() {
        System.out.println("Dessin d'une figure");
    }

    void deplacer(int x, int y) {
        System.out.println("Déplacement vers x=" + x + ", y=" + y);
    }

    void redimensionner(double facteur) {
        System.out.println("Redimensionnement de facteur " + facteur);
    }
}

class Cercle extends Figure {
    private double rayon;

    Cercle(double rayon) {
        this.rayon = rayon;
    }

    void dessiner() {
        System.out.println("Dessin d'un Cercle de rayon " + rayon);
    }

    double calculerPerimetre() {
        return 2 * Math.PI * rayon;
    }

    double calculerSurface() {
        return Math.PI * rayon * rayon;
    }
}

class Triangle extends Figure {
    private double base;
    private double hauteur;

    Triangle(double base, double hauteur) {
        this.base = base;
        this.hauteur = hauteur;
    }

    void dessiner() {
        System.out.println("Dessin d'un Triangle de base " + base);
    }

    double calculerPerimetre() {
        return 3 * base; 
    }

    double calculerSurface() {
        return (base * hauteur) / 2;
    }
}
