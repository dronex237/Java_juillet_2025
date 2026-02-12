package Ferry;

import java.util.ArrayDeque;
import java.util.Deque;

public class CarFerry extends Vehicule {
    protected float chargeLimite;
    protected Deque<Vehicule> pileDeGauche;
    protected Deque<Vehicule> pileDeDroit;


    public CarFerry(String model, String immatriculation, float poids_a_Vide, float longueur, float chargeLimite) {
        super(model, immatriculation, poids_a_Vide, longueur);
        this.chargeLimite = chargeLimite;
        this.pileDeDroit = new ArrayDeque<>();
        this.pileDeGauche = new ArrayDeque<>();
    }

    public float getCharge(){
        float poids_vehicule_gauche = (float) this.pileDeGauche.stream().mapToDouble(Vehicule::getPoids).sum();
        float poids_vehicule_droite = (float) this.pileDeDroit.stream().mapToDouble(Vehicule::getPoids).sum();
        return poids_vehicule_droite + poids_vehicule_gauche;
    }
    public float poidsCarFerry() {
        return this.getPoids() + this.getCharge();
    }
}

