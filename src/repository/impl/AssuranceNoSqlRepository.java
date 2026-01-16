package repository.impl;

//=======================on a besoin de ca ici c'est un
// exemple pour montrer qu'on peut implementer plusieurs a travers l'interfaceassurance=======================
import entity.Assurance;
import repository.InterfaceAssurance;

import java.util.List;

public class AssuranceNoSqlRepository implements InterfaceAssurance {


    @Override
    public List<Assurance> getAssurances() {
        return List.of();
    }

    @Override
    public void insetAssurance(Assurance assurance) {

    }

    @Override
    public void deleteAssurance(int id) {

    }

    @Override
    public Assurance getAssurance(int id) {
        return null;
    }

    @Override
    public void updateAssurance(Assurance assurance) {

    }
}
