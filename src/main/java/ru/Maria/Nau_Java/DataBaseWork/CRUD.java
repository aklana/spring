package ru.Maria.Nau_Java.DataBaseWork;

public interface CRUD<T, ID> {
    void create(T entity);
    T read(ID id);
    void update(T entity);
    void delete(ID id);
}
