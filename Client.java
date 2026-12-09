package agenceLocation;



public class Client {

    private int idClient;
    private String nom;
    private String telephone;
    private String adresse;

    public Client(int idClient, String nom, String telephone, String adresse) {
        this.idClient = idClient;
        this.nom = nom;
        this.telephone = telephone;
        this.adresse = adresse;
    }

    public int getIdClient() {
        return idClient;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

 
    public String toString() {
        return "Client [idClient=" + idClient + ", nom=" + nom+ ", telephone=" + telephone+ ", adresse=" + adresse + "]";
    }
}
