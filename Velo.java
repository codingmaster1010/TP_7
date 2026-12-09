
package agenceLocation;

public class Velo extends Materiel {

    private int nombreVitesses;
    private String typeVelo;

    public Velo(int id, String marque, double prixLocation,boolean disponible, int nombreVitesses, String typeVelo) {

        super(id, marque, prixLocation, disponible);
        this.nombreVitesses = nombreVitesses;
        this.typeVelo = typeVelo;
    }

    public int getNombreVitesses() {
        return nombreVitesses;
    }

    public void setNombreVitesses(int nombreVitesses) {
        this.nombreVitesses = nombreVitesses;
    }

    public String getTypeVelo() {
        return typeVelo;
    }

    public void setTypeVelo(String typeVelo) {
        this.typeVelo = typeVelo;
    }

    @Override
    public String toString() {
        return "Velo [id=" + getId() + ", marque=" + getMarque() + ", prixLocation=" + getPrixLocation()+ ", nombreVitesses=" + nombreVitesses+ ", typeVelo=" + typeVelo+ ", disponible=" + isDisponible() + "]";
    }
}
