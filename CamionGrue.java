package agenceLocation;

public class CamionGrue extends Materiel {
	private double capaciteLevage;
	private double hMax;
	public CamionGrue(int id, String marque,double prixLocation,boolean disponible,double capaciteLevage,double hMax) {
		super(id, marque, prixLocation, disponible);
		this.capaciteLevage=capaciteLevage;
		this.hMax=hMax;
	}
	public double getCapaciteLevage() {
		return capaciteLevage;
	}
	public double getHmax() {
		return hMax;
	}
	public void setCapaciteLevage(double capaciteLevage) {
		this.capaciteLevage=capaciteLevage;
	}
	public void sethMax(double hMax) {
		this.hMax=hMax;
	}
	public String toString() {
		return super.toString()+"CamionGrue[ capaciteLevage  "+capaciteLevage+"  hMax "+ hMax +" ]";
		
	}

}
