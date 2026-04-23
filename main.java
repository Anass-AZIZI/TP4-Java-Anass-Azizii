package exercie4;

public class main {
    public static void Main(String[] args) {
        Animal[] mesAnimaux = new Animal[2];
        mesAnimaux[0] = new Chien();
        mesAnimaux[1] = new Chat();

        System.out.println("Comportements Dynamiques");
        for (Animal a : mesAnimaux) {
            a.crier();
            a.dormir();
        }
    }
}