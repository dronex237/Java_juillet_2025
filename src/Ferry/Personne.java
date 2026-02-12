package Ferry;

import java.time.LocalDate;

public abstract class Personne {
    private String nom;
    private String prenom;
    private LocalDate dateDeNaissance;
    private String addresse;

    public static final int POIDS_MOYEN = 60;

    public Personne(String nom, String prenom, LocalDate dateDeNaissance, String addresse) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateDeNaissance = dateDeNaissance;
        this.addresse = addresse;
    }

    public abstract void voyager();

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public LocalDate getDateDeNaissance() {
        return dateDeNaissance;
    }

    public void setDateDeNaissance(LocalDate dateDeNaissance) {
        this.dateDeNaissance = dateDeNaissance;
    }

    public String getAddresse() {
        return addresse;
    }

    public void setAddresse(String addresse) {
        this.addresse = addresse;
    }

    @Override
    public String toString() {
        return "{\n" +
                "nom= " + this.nom + ",\n" +
                "prenom= " + this.prenom + ",\n"+
                "dateDeNaissance= " + this.dateDeNaissance + ",\n"+
                "addresse= " + this.addresse + ",\n"+
                "}";
    }
}
