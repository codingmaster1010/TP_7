package agenceLocation;

public class Camion extends Materiel {
	private double capacite;
	private int nbrRoues;
	public Camion(int id, String marque,double prixLocation,boolean disponible,double capacite,int nbrRoues) {
		super( id,  marque,prixLocation, disponible);
		this.capacite=capacite;
		this.nbrRoues=nbrRoues;
	}
	public double getCapaciteChargement() {
		return capacite;
	}
	public void setCapaciteChargement(double capacite) {
		this.capacite=capacite;
	}
	public String toString() {
		return super.toString()+"Camion[ capacite  "+capacite+"  nbrRoues "+nbrRoues+" ]";
		
	}

}
