package tn.esprit.autoloc.autolocapi.service;

import java.util.List;

/**
 * Interface générique complète — regroupe les 3 interfaces :
 * - IReadGenericService  : findById, findAll
 * - IWriteGenericService : create, update, deleteById
 * - ICheckGenericService : check
 */
public interface IGenericService<T, ID>
        extends IReadGenericService<T, ID>,
                IWriteGenericService<T, ID>,
                ICheckGenericService<T, ID> {
}
