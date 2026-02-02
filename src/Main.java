import entity.Assurance;
import repository.impl.AssuranceRepository;
import repository.InterfaceCrud;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        /// ===========================C'EST SEULEMENT POUR VERIFIER LA CONNECTION=================
        //on instancie
        //Database database= new Database();
        //maintenant on appelle la fonction getconnection pour la connexion
        //database.getConnection();
        //=========================FIN===============================



        //on instancie
        AssuranceRepository assuranceRepository = new AssuranceRepository();


        //========================on insert. Le numéro est géré par la classe=============================================
        // assuranceRepository.insert(new Assurance("aminata", 2000000));
        //========================fin==========================================

        //=====================suppression=============================
        // assuranceRepository.delete(1);
        //===========================fin======================================


        //=========================récupération par id==============================
        Assurance assurance1 = assuranceRepository.get(2);
        System.out.println(assurance1);
        //===============================fin========================================



        //====================mise à jour =================================
        Assurance assurance = assuranceRepository.get(2);
        if (assurance != null) {
            assurance.setMontantCotisation(20000001);
            assurance.setNomClient("tata");
            assuranceRepository.update(assurance);
        }
        //===========================fin==============================


        //==========================get all() affiche========================================
        List<Assurance> assurances = assuranceRepository.getAll();
        for (Assurance a : assurances) {
            System.out.println(a);
        }
        //=======================fin=====================================================

    }
}