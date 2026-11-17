package tn.esprit.autoloc.autolocapi.service;

public interface ICheckGenericService<T> {
    boolean check(T entity, boolean isNew);
}
