package tn.esprit.autoloc.autolocapi.service;

/**
 * Interface générique complète — regroupe les 3 interfaces :
 * - IReadGenericService  : findById, findAll
 * - IWriteGenericService : create, update, deleteById
 * - ICheckGenericService : check
 */
public interface IGenericService<T, I>
        extends IReadGenericService<T, I>,
                IWriteGenericService<T, I>,
                ICheckGenericService<T> {
}
