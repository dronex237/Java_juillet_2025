package Ferry;

import java.time.LocalDate;

public class Voyageur extends Personne {

    private LocalDate dateDeVoyage;

    public Voyageur(String nom, String prenom, LocalDate dateDeNaissance, String addresse) {
        super(nom, prenom, dateDeNaissance, addresse);
    }

    @Override
    public void voyager() {

    }

    @Override
    public String toString() {

        return super.toString().substring(0, super.toString().length() - 3) + ",\n" +
                "dateDeVoyage= " + this.dateDeVoyage + ",\n" +
                "}";
    }
}
