package Ferry;

import java.util.List;

import static Ferry.Personne.POIDS_MOYEN;


public class Voiture  extends Vehicule {
    protected int nombreMaximumDePassagers;
    protected List<Voyageur> listePassagers;

    public Voiture(String model, String immatriculation, float poids_a_Vide, float longueur, int nombreMaximumDePassagers, List<Voyageur> listePassagers) {
        super(model, immatriculation, poids_a_Vide, longueur);
        this.nombreMaximumDePassagers = nombreMaximumDePassagers;
        this.listePassagers = listePassagers;
    }

    public int monter(Voyageur p){
        if(this.listePassagers.size() == this.nombreMaximumDePassagers){
            throw new Error("Il ya plus de places disponibles dans le vehicule");
        }
        if(this.listePassagers.contains(p)){
            throw new Error("Le passager deja a bord");
        }
        this.listePassagers.add(p);
        return this.listePassagers.size();
    }

    public boolean descendre(Voyageur p){
        if(this.listePassagers.contains(p)){
            this.listePassagers.remove(p);
            return true;
        }
            return false;
    }

    public float getPoidsPassagers(){
        float poids_passagers = 0;
        poids_passagers = listePassagers.size() * POIDS_MOYEN;
        return poids_passagers;
    }

    public float poidsVoiture(){
        return this.getPoidsPassagers() + this.getPoids();
    }

    @Override
    public String toString() {
        return super.toString().substring(0, super.toString().length() - 3) + ",\n" +
                "listePassagers= " + this.listePassagers + ",\n" +
                "}";
    }

}
