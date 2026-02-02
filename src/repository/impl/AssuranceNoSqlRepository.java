package repository.impl;

import repository.InterfaceCrud;
import entity.Assurance;

import java.util.List;

public class AssuranceNoSqlRepository implements InterfaceCrud<Assurance> {

    @Override
    public List<Assurance> getAll() {
        return List.of();
    }

    @Override
    public void insert(Assurance assurance) {
        // Implémentation pour NoSQL (MongoDB, etc.)
    }

    @Override
    public void delete(int id) {
        // Implémentation pour NoSQL
    }

    @Override
    public Assurance get(int id) {
        return null;
    }

    @Override
    public void update(Assurance assurance) {
        // Implémentation pour NoSQL
    }
}