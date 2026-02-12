package Ferry;

import java.util.List;

public class Camion extends Vehicule{

    protected List<Colis> cargaison;

    public Camion(String model, String immatriculation, float poids_a_Vide, float longueur) {
        super(model, immatriculation, poids_a_Vide, longueur);
        this.cargaison = cargaison;
    }

    public int ajouter(Colis c){
        this.cargaison.add(c);
        return cargaison.size();
    }

    public boolean retirer(Colis c){
        return cargaison.remove(c);
    }

    public float getPoidsCargaison(){
        float poids_cargaison = 0;

//        1ere methode
//        for(int i = 0; i < cargaison.size() ; i++ ){
//          poids_cargaison = poids_cargaison + cargaison.get(i).getPoids();
//        }


//        2eme methode
//        for (Colis c : cargaison){
//            poids_cargaison += c.getPoids();
//        }

//        3eme methode
        poids_cargaison = (float) this.cargaison.stream().mapToDouble(Colis::getPoids).sum();
      return poids_cargaison;
    }

    public float poidsCamion() {
        float poids = this.getPoids() + this.getPoidsCargaison();
        return poids ;
    }

    @Override
    public String toString() {
        return super.toString().substring(0, super.toString().length() - 3) + ",\n" +
                "cargaison= " + this.cargaison + ",\n" +
                "}";
    }


}
