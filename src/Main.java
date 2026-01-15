//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //====================polymorphisme d'objet(tableau qui vas garder tous les tableaux)===========================
        Assurance[] assurances=new Assurance[6];


        //===================assurance auto========================================
        AssuranceAutomobile assuranceAutomobile=new AssuranceAutomobile(
                "modou diop",
                100000,
                "AD124DK",
                5,
                10
        );
        AssuranceAutomobile assuranceAutomobile2=new AssuranceAutomobile(
                "ami diop",
                10000,
                "AD120DK",
                10,
                20
        );
        //===================fin===================================================



        //===================assurance habitat========================================
        AssuranceHabitation assuranceHabitation=new AssuranceHabitation(
                "awa diop",
                10000,
                "dakar",
                250,
                false
        );
        AssuranceHabitation assuranceHabitation2=new AssuranceHabitation(
                "tata diop",
                10000,
                "thies",
                200,
                false
        );
        //===================fin==============================================


        //========================Assurance vie===========================
        AssuranceVie assuranceVie=new AssuranceVie(
                "DARO diop",
                20000,
                20,
                2000,
                "daro"
        );
        AssuranceVie assuranceVie2=new AssuranceVie(
                "pape diop",
                30000,
                30,
                3000,
                "pape"
        );
        //=============================fin==================================



        //======================les 6 tableau============================
        assurances[0]=assuranceAutomobile;
        assurances[1]=assuranceAutomobile2;
        assurances[2]=assuranceHabitation;
        assurances[3]=assuranceHabitation2;
        assurances[4]=assuranceVie;
        assurances[5]=assuranceVie2;
        //==========fin====================




    //========================instancier gestionnaireAssurance=======================
    GestionnaireAssurance gestionnaireAssurance=new GestionnaireAssurance();

    //les testes ca permet d'afficher tous les assurances en un seul tableau
       // gestionnaireAssurance.afficherInfos(assurances);

        //=======AssuranceEnum ca permet de preciser quel assurance on veut afficher===========
    gestionnaireAssurance.afficherInfos(assurances,AssuranceEnum.vie.label);



}
}