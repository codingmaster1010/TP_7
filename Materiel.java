package agenceLocation;

public class Materiel {
	private int id;
	private String marque;
	private double prixLocation;
	private boolean disponible;
	public Materiel(int id, String marque,double prixLocation,boolean disponible) {
		this.id=id;
		this.marque=marque;
		this.prixLocation=prixLocation;
		this.disponible=disponible;	
	}
	public int getId() {
		return id;
	}
	public String getMarque() {
		return marque;
	}
	public double getPrixLocation() {
		return prixLocation;
	}
	public void setMarque(String marque) {
		this.marque=marque;
	}
	public void setPrixlocation(double prixLocation) {
		this.prixLocation=prixLocation;
	}
	public void setId(int id) {
		this.id=id;
	}
	public boolean isDisponible() {
		return disponible;
		
	}
	public void setDisponible(boolean disponible) {
		this.disponible=disponible;
		
	}
	public String toString() {
		return "materiel [ id "+id+"  marque  "+marque+"  prixLocation "+ prixLocation+"  disponibilité  "+disponible+ "  ]";
	}

}
