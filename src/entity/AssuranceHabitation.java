package entity;

public class AssuranceHabitation extends Assurance {
    //Les attributs spécifiques a entity.Assurance Habitation
    private String adresse;
    private double superficie;
    private boolean zoneRisque;


//====================constructeur===============================
    public AssuranceHabitation(String nomClient, double montantCotisation, String adresse, double superficie, boolean zoneRisque) {
        super(nomClient, montantCotisation);
        this.adresse = adresse;
        this.superficie = superficie;
        this.zoneRisque = zoneRisque;
    }
    //=====================fin=====================================

    @Override
    public double calculerPrime() {
        return montantCotisation *(1 + superficie/1000) *(zoneRisque ? 1.3 : 1.0);
    }

    @Override
    public String getTypeAssurance() {
        return "entity.Assurance Habitation";
    }


    //=========================to string=======================================

    @Override
    public String toString() {
        return "entity.AssuranceHabitation{" +
                "adresse='" + adresse + '\'' +
                ", superficie=" + superficie +
                ", zoneRisque=" + zoneRisque +
                ", numeroContrat='" + numeroContrat + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montantCotisation=" + montantCotisation +
                '}';
    }


    //===========================fin=======================================
}
