package parcours;

public class Parcours {
	private String intitule;
	private String villDepart;
	private int duree;
	public Parcours(String intitule,String villDepart,int duree) {
		this.duree=duree;
		this.intitule=intitule;
		this.villDepart=villDepart;
	}
	public String getIntitule(){
		return intitule;
	}
	public String getVillDepart() {
		return villDepart;
	}
	
	public int getDuree() {
		return duree;
	}
		public void setDuree(int duree) {
			this .duree=duree;
		}
	public String toString() {
		return "Parcours[ villDepart   " + villDepart+ "      intitule "+ intitule+"   duree "+duree+ "]";
		
	}

}
