package parcours;

public class ParcoursGuide extends Parcours {
	private String nomGuide;
	public ParcoursGuide(String intitule,String villDepart,int duree,String nomGuide) {
		super(intitule,villDepart,duree);
		this.nomGuide=nomGuide;
		
	}
	public String getNomGuide() {
		return nomGuide;
	}
	public String toString() {
		return super.toString() + "parcoursGuide [ nom de guide  "+ nomGuide + "  ] ";
	}

}
