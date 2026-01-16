package repository.impl;

import repository.InterfaceCrud;

import java.util.List;

public class TypeAssuranceRepository implements InterfaceCrud {
    @Override
    public List getAll() {
        return List.of();
    }

    @Override
    public void insert(Object o) {

    }

    @Override
    public void delete(int id) {

    }

    @Override
    public Object get(int id) {
        return null;
    }

    @Override
    public void update(Object o) {

    }
}
