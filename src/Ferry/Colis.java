package Ferry;

public class Colis {
    private float poids;
    private float description;

    public Colis(float description, float poids) {
        this.description = description;
        this.poids = poids;
    }

    public float getPoids() {
        return poids;
    }

    public float getDescription() {
        return description;
    }

    public void setPoids(float poids) {
        this.poids = poids;
    }

    public void setDescription(float description) {
        this.description = description;
    }



    @Override
    public String toString() {
        return "{\n" +
                "poids= " + this.poids + ",\n" +
                "description= " + this.description + ",\n"+

                "}";
    }
}

