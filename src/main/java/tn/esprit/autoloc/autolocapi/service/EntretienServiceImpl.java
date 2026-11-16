package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.domain.Entretien;
import tn.esprit.autoloc.autolocapi.repository.IEntretienRepository;

@Service
public class EntretienServiceImpl extends GenericServiceImpl<Entretien, Long>
        implements IEntretienService {

    public EntretienServiceImpl(IEntretienRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Entretien e, boolean isNew) {
        return e.getType() != null
            && e.getDateEntretien() != null
            && e.getCout() != null
            && Utils.isNotEmpty(e.getPrestataire());
    }

    @Override public String getEntityName() { return "Entretien"; }
    @Override public Long getId(Entretien e) { return e.getIdEntretien(); }

    @Override
    public void setFields(Entretien existingEntity, Entretien entity) {
        existingEntity.setType(entity.getType());
        existingEntity.setDateEntretien(entity.getDateEntretien());
        existingEntity.setCout(entity.getCout());
        existingEntity.setDescription(entity.getDescription());
        existingEntity.setPrestataire(entity.getPrestataire());
        existingEntity.setProchaineEcheance(entity.getProchaineEcheance());
    }
}
