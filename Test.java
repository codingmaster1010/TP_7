
package agenceLocation;

import java.time.LocalDate;

public class Test {

    public static void main(String[] args) {

        IGestion agence = new Agence();

        Camion c1 = new Camion(1, "Mercedes", 250, true, 15, 6);

        CamionGrue c2 = new CamionGrue(2, "Volvo", 400, true, 20, 30);

        Velo v1 = new Velo(3, "Decathlon", 15, true, 21, "VTT");

        Trotinette t1 = new Trotinette(4, "Xiaomi", 25, true, true, 40);

        Client client1 = new Client(1, "Ahmed", "22123456", "Monastir");

        System.out.println("   AJOUT DES MATERIELS   ");

        agence.ajouterMateriel(c1);
        agence.ajouterMateriel(c2);
        agence.ajouterMateriel(v1);
        agence.ajouterMateriel(t1);

        System.out.println("\n    AFFICHAGE  DE TOUS LES MATERIELS    ");

        agence.afficherMateriels();

        System.out.println("\n     AFFICHER LES MATERIELS DISPONIBLES     ");

        agence.afficherDisponibles();

        System.out.println("\n    RECHERCHER UN MATERIEL   ");

        Materiel m = agence.rechercherMateriel(1);

        if (m != null) {
            System.out.println(m);
        } else {
            System.out.println("Materiel introuvable.");
        }

        System.out.println("\n    MODIFIER UN MATERIEL    ");

        agence.modifierMateriel(1, "Mercedes Actros", 300);

        agence.afficherMateriels();

        System.out.println("\n    LOUER UN MATERIEL    ");

        LocalDate debut = LocalDate.of(2026, 12, 9);
        LocalDate fin = LocalDate.of(2026, 12, 12);

        agence.louerMateriel(1, client1, debut, fin);

        System.out.println("\n   AFFICHER LES LOCATIONS    ");

        agence.afficherLocations();

        System.out.println("\n    MATERIELS DISPONIBLES APRES LOCATION    ");

        agence.afficherDisponibles();

        System.out.println("\n     RETOURNER LE MATERIEL    ");

        agence.retournerMateriel(1);

        System.out.println("\n    MATERIELS DISPONIBLES APRES RETOUR    ");

        agence.afficherDisponibles();

        System.out.println("\n    SUPPRIMER UN MATERIEL   ");

        agence.supprimerMateriel(4);

        System.out.println("\n      LISTE FINALE DES MATERIELS    ");

        agence.afficherMateriels();
    }
}
