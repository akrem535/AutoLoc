package tn.esprit.autoloc.autolocapi.service;

public interface IWriteGenericService<T, I> {
    T create(T entity);
    T update(I id, T entity);
    void deleteById(I id);
}
