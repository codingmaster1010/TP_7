

package agenceLocation;
import java.time.LocalDate;
import java.util.ArrayList;

public class Agence implements IGestion {

    private ArrayList<Materiel> listeMateriels;
    private ArrayList<Location> listeLocations;
    private int compteurLocation;

    public Agence() {
        listeMateriels = new ArrayList<>();
        listeLocations = new ArrayList<>();
        compteurLocation = 1;
    }

    
    public void ajouterMateriel(Materiel m) {

        if (rechercherMateriel(m.getId()) != null) {
            System.out.println("Ce materiel existe deja.");
            return;
        }

        listeMateriels.add(m);
        System.out.println("Materiel ajoute avec succes.");
    }

   
    public void afficherMateriels() {

        if (listeMateriels.isEmpty()) {
            System.out.println("Aucun materiel disponible.");
            return;
        }

        for (Materiel m : listeMateriels) {
            System.out.println(m);
        }
    }

  
    public void afficherDisponibles() {

        boolean trouve = false;

        for (Materiel m : listeMateriels) {
            if (m.isDisponible()) {
                System.out.println(m);
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Aucun materiel disponible.");
        }
    }

  
    public Materiel rechercherMateriel(int id) {

        for (Materiel m : listeMateriels) {
            if (m.getId() == id) {
                return m;
            }
        }

        return null;
    }

  
    public void modifierMateriel(int id, String marque, double prix) {

        Materiel m = rechercherMateriel(id);

        if (m == null) {
            System.out.println("Materiel introuvable.");
            return;
        }

        m.setMarque(marque);
        m.setPrixlocation(prix);

        System.out.println("Materiel modifie avec succes.");
    }

    
    public void supprimerMateriel(int id) {

        Materiel m = rechercherMateriel(id);

        if (m == null) {
            System.out.println("Materiel introuvable.");
            return;
        }

        if (!m.isDisponible()) {
            System.out.println("Impossible de supprimer : materiel en location.");
            return;
        }

        listeMateriels.remove(m);
        System.out.println("Materiel supprime avec succes.");
    }

    
    public void louerMateriel(int id, Client c,
                              LocalDate debut, LocalDate fin) {

        Materiel m = rechercherMateriel(id);

        if (m == null) {
            System.out.println("Materiel introuvable.");
            return;
        }

        if (!m.isDisponible()) {
            System.out.println("Ce materiel n'est pas disponible.");
            return;
        }

        if (fin.isBefore(debut)) {
            System.out.println("Dates invalides.");
            return;
        }

        Location location = new Location(
            compteurLocation,
            debut,
            fin,
            c,
            m
        );

        compteurLocation++;
        listeLocations.add(location);
        m.setDisponible(false);

        System.out.println("Location effectuee avec succes.");
    }

   
    public void retournerMateriel(int id) {

        for (Location l : listeLocations) {

            if (l.getMateriel().getId() == id && !l.isTerminee()) {

                l.effectuerRetour();

                System.out.println("Retour effectue avec succes.");
                System.out.println("Montant a payer : "
                        + l.calculerMontant() + " DT");

                return;
            }
        }

        System.out.println("Aucune location active pour ce materiel.");
    }

    
    public void afficherLocations() {

        if (listeLocations.isEmpty()) {
            System.out.println("Aucune location.");
            return;
        }

        for (Location l : listeLocations) {
            System.out.println(l);
        }
    }
}
