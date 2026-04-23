package exerice1;
public class etudiant extends personne {
    String niveauEtude;
    double moyenne;
    public etudiant(String nom, String prenom, int age, String niveauEtude, double moyenne) {
        super(nom, prenom, age); 
        this.niveauEtude = niveauEtude;
        this.moyenne = moyenne;
    }
    public String calculerMention() {
        if (moyenne >= 16) return "Tres Bien";
        if (moyenne >= 14) return "Bien";
        if (moyenne >= 12) return "Assez Bien";
        if (moyenne >= 10) return "Passable";
        return "Ajourne";
    }
    public boolean estAdmis() {
        return moyenne >= 10;
    }
    public void afficherProfil() {
        super.afficherInformations(); 
        System.out.println("Niveau: " + niveauEtude + " | Moyenne: " + moyenne + " | Resultat: " + (estAdmis() ? "Admis" : "Refuse"));
    }
}
