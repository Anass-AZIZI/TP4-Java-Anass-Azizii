package exerice1;

public class personne {
    String nom;
    String prenom;
    int age;

    public personne(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }
    public void afficherInformations() {
        System.out.println("Nom : " + nom + " | Prénom : " + prenom + " | Age : " + age);
    }

    public boolean estMajeur() {
        return age >= 18;
    }
    public String sePresenter() {
        return "Je m'appelle " + prenom + " " + nom + ".";
    }
}
