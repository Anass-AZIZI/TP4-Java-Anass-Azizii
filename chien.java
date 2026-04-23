package exercie4;
class Chien extends Animal {
    public void crier() {
        System.out.println("RRRRRR.. 3abb 3abb");
    }

    public void garder() {
        System.out.println("Le chien garde la maison");
    }

    public void jouer() {
        System.out.println("Le chien joue avec sa balle");
    }
}

class Chat extends Animal {
    public void crier() {
        System.out.println("miaawwwww");
    }

    public void ronronner() {
        System.out.println("Le chat ronronne");
    }
    public void grimper() {
        System.out.println("Le chat grimpe sur l'arbre");
    }
}
