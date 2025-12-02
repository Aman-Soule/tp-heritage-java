package entities;

public class Employe extends Personne
{
    private String fonction;
    private int salaire;
    public Employe() {}

    public Employe(String nom, String prenom, int age, String fonction, int salaire) {
        super(nom, prenom, age);
        this.fonction = fonction;
        this.salaire = salaire;
    }

    public String getFonction() {
        return fonction;
    }

    public void setFonction(String fonction) {
        this.fonction = fonction;
    }

    public int getSalaire() {
        return salaire;
    }

    public void setSalaire(int salaire) {
        this.salaire = salaire;
    }
    @Override
    public String toString() {
        return "Nom : " + getNom() + " Prenom :  "+ getPrenom() + " Age : " + getAge() + " Salaire : " + getSalaire()+ "Fonction " + getFonction();
    }
}
