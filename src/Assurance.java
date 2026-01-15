public abstract class Assurance {
    //Les attributs communs à toutes les assurances
    protected String numeroContrat;
    protected String nomClient;
    protected double montantCotisation;



    //================compteur Attribut statique====================
    private static int  compteurContrats=0;
    //=========================fin===========================



    //============constructeur =====================================
    public Assurance(String nomClient, double montantCotisation) {
        this.nomClient = nomClient;
        this.montantCotisation = montantCotisation;
        this.numeroContrat=generateNumeroContrat();
    }
    //===pour gerer le format du numero====
    private String generateNumeroContrat(){
        //la fonction format permet de donner le format en java
        return String.format("%04d",compteurContrats++);
    }
    //==========================fin======================================



    //===========================Méthodes concrètes===================
    public  double calculerCoutTotal(int nbAnnees){
        return nbAnnees*calculerPrime();

    }
    //===========================fin===============================



    //=====================getter et setter============================================
    public String getNumeroContrat() {
        return numeroContrat;
    }

    public void setNumeroContrat(String numeroContrat) {
        this.numeroContrat = numeroContrat;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public double getMontantCotisation() {
        return montantCotisation;
    }

    public void setMontantCotisation(double montantCotisation) {
        this.montantCotisation = montantCotisation;
    }

    public static int getCompteurContrats() {
        return compteurContrats;
    }

    public static void setCompteurContrats(int compteurContrats) {
        Assurance.compteurContrats = compteurContrats;
    }
    //===================================fin==================================



    //===========================Méthode statique===================================
    public static int getNombreContrats(){
        return compteurContrats;
    }
    //================================fin=============================================



    //=============================to string========================================
    @Override
    public String toString() {
        return "Assurance{" +
                "numeroContrat='" + numeroContrat + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montantCotisation=" + montantCotisation +
                '}';
    }
    //=================================fin============================================



    //=====================================Méthodes abstraites======================
    public  abstract double calculerPrime();
    public abstract String getTypeAssurance();
    //=============================fin=====================================
}
