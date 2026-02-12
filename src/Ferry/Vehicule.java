package Ferry;

public class Vehicule {
    protected String model;
    protected String immatriculation;
    protected float kilometrage;
    protected float poids_a_Vide;
    protected float longueur;
    protected float reserve_de_carburant;
    protected Conducteur conducteur;

    public Vehicule(String model, String immatriculation, float poids_a_Vide, float longueur) {
        this.model = model;
        this.immatriculation = immatriculation;
        this.poids_a_Vide = poids_a_Vide;
        this.longueur = longueur;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public float getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(float kilometrage) {
        this.kilometrage = kilometrage;
    }

    public float getPoids_a_Vide() {
        return poids_a_Vide;
    }

    public void setPoids_a_Vide(float poids_a_Vide) {
        this.poids_a_Vide = poids_a_Vide;
    }

    public float getLongueur() {
        return longueur;
    }

    public void setLongueur(float longueur) {
        this.longueur = longueur;
    }

    public float getReserve_de_carburant() {
        return reserve_de_carburant;
    }

    public void setReserve_de_carburant(float reserve_de_carburant) {
        this.reserve_de_carburant = reserve_de_carburant;
    }

    public Conducteur getConducteur() {
        return conducteur;
    }

    public void ChangeConducteur(Conducteur conducteur) {
        if(conducteur.ObtenirPermis()){
            this.conducteur = conducteur;
        }
    }

    public float getPoids(){
        float poids = this.poids_a_Vide + this.reserve_de_carburant;
        if(this.conducteur != null){
            poids += Personne.POIDS_MOYEN;
        }
        return poids;
    }

    public float allerAlaPompe(float Quantite){
        if(Quantite >= 0){
            this.reserve_de_carburant += Quantite;
        }
        return this.reserve_de_carburant;
    }

    public float rouler (float distance, float taux_consommation){
        if(this.conducteur == null){
            throw new Error("Impossible de rouler car le conducteur est absent");
        }
        float consommation = taux_consommation * distance;
        if(consommation > this.reserve_de_carburant) {
            throw new Error("Impossible de rouler");

        }   else {
            return this.kilometrage + distance;
        }

    }



    @Override
    public String toString() {
        return "{model= " + this.model + ",\n" +
                "immatriculation= " + this.immatriculation + ",\n"+
                "kilometrage= " + this.kilometrage + ",\n"+
                "poids_a_Vide= " + this.poids_a_Vide + ",\n"+
                "longueur= " + this.longueur + ",\n"+
                "reserve_de_carburant= " + this.reserve_de_carburant + ",\n"+
                "conducteur= " + this.conducteur + ",\n"+
    "}";
    }
}
