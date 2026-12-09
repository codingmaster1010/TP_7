package agenceLocation;




import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Location {

    private int idLocation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Client client;
    private Materiel materiel;
    private boolean terminee;

    public Location(int idLocation, LocalDate dateDebut,
                    LocalDate dateFin, Client client, Materiel materiel) {

        this.idLocation = idLocation;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.client = client;
        this.materiel = materiel;
        this.terminee = false;
    }

    public double calculerMontant() {

        long jours = ChronoUnit.DAYS.between(dateDebut, dateFin);

        if (jours <= 0) {
            jours = 1;
        }

        return jours * materiel.getPrixLocation();
    }

    public void effectuerRetour() {

        if (!terminee) {
        
        	materiel.setDisponible(true);
            terminee = true;
            System.out.println("Retour effectue !");
        }
    }

    public boolean isTerminee() {
        return terminee;
    }

    public Materiel getMateriel() {
        return materiel;
    }

    public Client getClient() {
        return client;
    }

    public int getIdLocation() {
        return idLocation;
    }

   
    public String toString() {
        return "Location [idLocation=" + idLocation + ", dateDebut=" + dateDebut + ", dateFin=" + dateFin+ ", client=" + client.getNom()+ ", materiel=" + materiel.getId()+ ", montant=" + calculerMontant()+ ", terminee=" + terminee + "]";
    }
}

