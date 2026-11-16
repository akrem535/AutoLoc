package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;

@Service
public class EquipementServiceImpl extends GenericServiceImpl<Equipement, Long>
        implements IEquipementService {

    public EquipementServiceImpl(IEquipementRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Equipement e, boolean isNew) {
        return Utils.isNotEmpty(e.getNom());
    }

    @Override public String getEntityName() { return "Equipement"; }
    @Override public Long getId(Equipement e) { return e.getIdEquipement(); }

    @Override
    public void setFields(Equipement existingEntity, Equipement entity) {
        existingEntity.setNom(entity.getNom());
        existingEntity.setDescription(entity.getDescription());
    }
}
