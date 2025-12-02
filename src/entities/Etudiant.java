package entities;

public class Etudiant extends Personne {

    private String classe;
    private double moyenne;

    public Etudiant() {}
    public Etudiant(String nom, String prenom, int age, String classe, double moyenne) {
        super(nom, prenom, age);
        this.classe = classe;
        this.moyenne = moyenne;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public double getMoyenne() {
        return moyenne;
    }

    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
    }
}
