package exercice7;

interface Volant {
    void voler();
    void atterrir();
    void changerAltitude(int altitude);
}

class Oiseau implements Volant {
    public void voler() {
        System.out.println("L'oiseau bat des ailes.");
    }

    public void atterrir() {
        System.out.println("L'oiseau se pose sur une branche.");
    }

    public void changerAltitude(int altitude) {
        System.out.println("L'oiseau plane à " + altitude + " mètres.");
    }

    void migrer() {
        System.out.println("L'oiseau part vers le sud.");
    }

    void construireNid() {
        System.out.println("L'oiseau prépare son nid.");
    }
}

class Avion implements Volant {
    public void voler() {
        System.out.println("L'avion décolle avec ses réacteurs.");
    }

    public void atterrir() {
        System.out.println("L'avion se pose sur la piste.");
    }

    public void changerAltitude(int altitude) {
        System.out.println("L'avion monte à " + altitude + " pieds.");
    }

    void embarquerPassagers() {
        System.out.println("Embarquement en cours.");
    }

    void afficherAltitude() {
        System.out.println("Altitude actuelle affichée sur le radar.");
    }
}
