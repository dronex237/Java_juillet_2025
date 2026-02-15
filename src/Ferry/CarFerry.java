package Ferry;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class CarFerry extends Vehicule {
    protected float chargeLimite;
    protected Deque<Vehicule> pileDeGauche;
    protected Deque<Vehicule> pileDeDroit;
    protected List<Voyageur> listePassagersFerry ;


    public CarFerry(String model, String immatriculation, float poids_a_Vide, float longueur, float chargeLimite) {
        super(model, immatriculation, poids_a_Vide, longueur);
        this.chargeLimite = chargeLimite;
        this.pileDeDroit = new ArrayDeque<>();
        this.pileDeGauche = new ArrayDeque<>();
        this.listePassagersFerry =new ArrayList<>();
    }

    public float getCharge(){
        float poids_vehicule_gauche = (float) this.pileDeGauche.stream().mapToDouble(Vehicule::getPoids).sum();
        float poids_vehicule_droite = (float) this.pileDeDroit.stream().mapToDouble(Vehicule::getPoids).sum();
        return poids_vehicule_droite + poids_vehicule_gauche;
    }
    public float poidsCarFerry() {
        return this.getPoids() + this.getCharge();
    }

    //Enregistrement de plusieurs passagers
    public void ajouterPassagers(List<? extends Voyageur> passagers){
        listePassagersFerry.addAll(passagers);
    }

    public void Embarquer(Vehicule v){
        float longueurPileDeDroit =  (float) this.pileDeDroit.stream().mapToDouble(Vehicule::getLongueur).sum();
        float longueurPileDeGauche =  (float) this.pileDeGauche.stream().mapToDouble(Vehicule::getLongueur).sum();
        float poids_vehicule_gauche = (float) this.pileDeGauche.stream().mapToDouble(Vehicule::getPoids).sum();
        float poids_vehicule_droite = (float) this.pileDeDroit.stream().mapToDouble(Vehicule::getPoids).sum();

        if(this.getCharge()+v.getPoids() < this.chargeLimite){
            if((poids_vehicule_gauche < poids_vehicule_droite) && ((longueurPileDeGauche+v.longueur) < this.longueur) ){
                this.pileDeGauche.add(v);
                //Enregistrement de passagers
                if(v instanceof Voiture){
                    listePassagersFerry.addAll(((Voiture) v).listePassagers);
                }else if(v instanceof Camion){
                    listePassagersFerry.add(((Camion) v).conducteur);
                }

            }else if((poids_vehicule_gauche > poids_vehicule_droite) && ((longueurPileDeDroit+v.longueur) < this.longueur) ){
                this.pileDeDroit.add(v);
                //Enregistrement de passagers
                if(v instanceof Voiture){
                    listePassagersFerry.addAll(((Voiture) v).listePassagers);
                }else if(v instanceof Camion){
                    listePassagersFerry.add(((Camion) v).conducteur);
                }
            }
        }else {
            throw new Error("Le ferry ne peut plus recevoir de nouveaux vehicule");
        }
    }

    public void Debarquer(Vehicule v){
        float poids_vehicule_gauche = (float) this.pileDeGauche.stream().mapToDouble(Vehicule::getPoids).sum();
        float poids_vehicule_droite = (float) this.pileDeDroit.stream().mapToDouble(Vehicule::getPoids).sum();

        if(poids_vehicule_gauche < poids_vehicule_droite){
            this.pileDeDroit.remove(v);
        }else{
            this.pileDeGauche.add(v);
        }
    }

    public float PropVoiture(){
        int nombreDeVoitureDeGauche =  0;
        int nombreDeVoitureDeDroit =  0;
        float proportion = 0;
        for(Vehicule v: pileDeGauche){
            if(v instanceof Voiture){
                nombreDeVoitureDeGauche++;
            }
        }
        for(Vehicule v: pileDeDroit){
            if(v instanceof Voiture){
                nombreDeVoitureDeDroit++;
            }
        }
        proportion = (nombreDeVoitureDeGauche+nombreDeVoitureDeDroit) / (this.pileDeDroit.size()+this.pileDeGauche.size());
        return proportion;
    }

    public boolean Chercher(Voyageur p){
        if(listePassagersFerry.contains(p)){
            return true;
        }else{
            return false;
        }
    }


}

