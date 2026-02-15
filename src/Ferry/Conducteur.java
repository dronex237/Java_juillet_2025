package Ferry;

import java.time.LocalDate;
import java.util.Date;
import java.util.Locale;

public class  Conducteur extends Voyageur {
    private String numeroDePermis;

    public Conducteur(String nom, String prenom, LocalDate dateDeNaissance, String addresse) {
        super(nom, prenom, dateDeNaissance, addresse);
    }

    public String getNumeroDePermis() {
        return numeroDePermis;
    }

    public void setNumeroDePermis(String numeroDePermis) {
        this.numeroDePermis = numeroDePermis;
    }

    public boolean ObtenirPermis() {
        int age = (new Date()).getYear() - this.getDateDeNaissance().getYear();

        if (age < 18) {
            throw new Error("Permis refuse" + this.getNom() + " "
                    + this.getPrenom() + " au conducteur n'as pas l'age requis");
        } else {
            this.numeroDePermis = String.valueOf(Math.round(Math.random() * 1000));
            System.out.println("Permis accorde a " + this.getNom() + " " + this.getPrenom() + ".");
            System.out.println("Numero de permis: " + this.numeroDePermis);
            return true;
        }
    }

    @Override
    public String toString() {

        return super.toString().substring(0, super.toString().length() - 3) + ",\n" +
                "numeroDePermis= " + this.numeroDePermis + ",\n" +
                "}";
    }
}
