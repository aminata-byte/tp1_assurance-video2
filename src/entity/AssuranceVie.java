package entity;

public class AssuranceVie  extends Assurance{
    //Les attributs spécifiques à entity.Assurance Vie
    private int ageAssure;
    private double capitalGaranti;
    private String beneficiaire;


    //=============================constructeur=============================

    public AssuranceVie(String nomClient, double montantCotisation, int ageAssure, double capitalGaranti, String beneficiaire) {
        super(nomClient, montantCotisation);
        this.ageAssure = ageAssure;
        this.capitalGaranti = capitalGaranti;
        this.beneficiaire = beneficiaire;
    }
    //==========================fin==================================


    @Override
    public double calculerPrime() {
        return montantCotisation * (1 + ageAssure/100) * (capitalGaranti/100000);
    }

    @Override
    public String getTypeAssurance() {
        return "entity.Assurance vie";
    }


    //===========================to string ==================================

    @Override
    public String toString() {
        return "entity.AssuranceVie{" +
                "ageAssure=" + ageAssure +
                ", capitalGaranti=" + capitalGaranti +
                ", beneficiaire='" + beneficiaire + '\'' +
                ", numeroContrat='" + numeroContrat + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montantCotisation=" + montantCotisation +
                '}';
    }


    //=============================fin======================================
}
