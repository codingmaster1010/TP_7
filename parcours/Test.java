package parcours;

public class Test {
	public void main() {
	Parcours a1=new Parcours(" visite culturelle","Sousse",23);
	Parcours a2=new Parcours(" festivale","mahdia",40);
	ParcoursGuide b=new ParcoursGuide(" visite culturelle","Sousse",23," Sirine");
	ParcoursGuide c=new ParcoursGuide(" festivale","mahdia",40," youcef");
	System.out.println(a1);
	System.out.println(a2);
	System.out.println(b);
	a2.setDuree(43);
	System.out.println(a2);
	
	
	}
	
}
