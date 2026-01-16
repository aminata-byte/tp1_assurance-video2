package repository;

import java.util.List;

public interface InterfaceCrud<T> {

    public List<T> getAll();

    public void insert(T t);

    public void delete(int id);

    public T get(int id);

    public void update(T t);

}