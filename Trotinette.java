package agenceLocation;




public class Trotinette extends Materiel {

    private boolean electrique;
    private double autonomie;

    public Trotinette(int id, String marque, double prixLocation,boolean disponible, boolean electrique, double autonomie) {
        super(id, marque, prixLocation, disponible);
        this.electrique = electrique;
        this.autonomie = autonomie;
    }

    public boolean isElectrique() {
        return electrique;
    }

    public void setElectrique(boolean electrique) {
        this.electrique = electrique;
    }

    public double getAutonomie() {
        return autonomie;
    }

    public void setAutonomie(double autonomie) {
        this.autonomie = autonomie;
    }

    @Override
    public String toString() {
        return "Trottinette [id=" + getId()+ " marque=" + getMarque() + " prixLocation=" + getPrixLocation()+ " electrique=" + electrique + " autonomie=" + autonomie + " disponible=" + isDisponible() + "]";
    }
}

