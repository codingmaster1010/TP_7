package agenceLocation;

import java.time.LocalDate;

public interface IGestion {

    void ajouterMateriel(Materiel m);

    void afficherMateriels();

    void afficherDisponibles();

    Materiel rechercherMateriel(int id);

    void modifierMateriel(int id, String marque, double prix);

    void supprimerMateriel(int id);

    void louerMateriel(int id, Client c, LocalDate debut, LocalDate fin);

    void retournerMateriel(int id);

    void afficherLocations();
}
