public  class  AssuranceAutomobile extends Assurance{

    //Les attributs spécifiques a Assurance Automobile
    private String immatriculation;
    private  int puissanceFiscale;
    public int bonusMalus;


    //======================CONSTRUCTEUR AVEC ARGUMENT=========================
    public AssuranceAutomobile(String nomClient, double montantCotisation, String immatriculation, int puissanceFiscale, int bonusMalus) {
        super(nomClient, montantCotisation);
        this.immatriculation = immatriculation;
        this.puissanceFiscale = puissanceFiscale;
        this.bonusMalus = bonusMalus;
    }
    //===================================FIN================================



    @Override
    public double calculerPrime() {
        return montantCotisation * (1 + puissanceFiscale*0.05) * (bonusMalus/100);
    }

    @Override
    public String getTypeAssurance() {
        return "Assurance auto";

    }


    //==================to string=========================================
    @Override
    public String toString() {
        return "AssuranceAutomobile{" +
                "immatriculation='" + immatriculation + '\'' +
                ", puissanceFiscale=" + puissanceFiscale +
                ", bonusMalus=" + bonusMalus +
                ", numeroContrat='" + numeroContrat + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montantCotisation=" + montantCotisation +
                '}';
    }
    //===========================fin=========================================
}
