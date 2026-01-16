import entity.Assurance;
import repository.impl.AssuranceRepository;
import repository.InterfaceAssurance;

import java.awt.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        /// ===========================C'EST SEULEMENT POUR VERIFIER LA CONNECTION=================
        //on instancie
        //Database database= new Database();
        //maintenant on appelle la fontion getconnection pour la connexion
        //database.getConnection();
        //=========================FIN===============================



        //on instancie
        AssuranceRepository assuranceRepository=new AssuranceRepository();


        //========================on insert .le numero est gerer par la classe=============================================
       // assuranceRepository.insetAssurance(new Assurance("aminata",2000000));
        //========================fin==========================================

        //=====================suppresion=============================
        //assuranceRepository.deleteAssurance(1);
        //===========================fin======================================


        //=========================recuperation par id==============================
        assuranceRepository.getAssurance(2);
        //===============================fin========================================



        //====================mis a jour =================================
            Assurance assurance=assuranceRepository.getAssurance(2);
            assurance.setMontantCotisation(20000001);
            assurance.setNomClient("tata");
            assuranceRepository.updateAssurance(assurance);
        //===========================fin==============================


        //==========================get all()affiche========================================
//        List<Assurance> assurances= assuranceRepository.getAssurances();
//        for (Assurance assurance: assurances){
//            System.out.println(assurance);
//        }
        //=======================fin=====================================================




}
}