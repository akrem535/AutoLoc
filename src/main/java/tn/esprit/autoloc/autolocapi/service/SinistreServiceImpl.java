package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.domain.Sinistre;
import tn.esprit.autoloc.autolocapi.repository.ISinistreRepository;

@Service
public class SinistreServiceImpl extends GenericServiceImpl<Sinistre, Long>
        implements ISinistreService {

    public SinistreServiceImpl(ISinistreRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Sinistre s, boolean isNew) {
        return s.getDateSinistre() != null
            && Utils.isNotEmpty(s.getDescription())
            && s.getCoutReparation() != null
            && s.getPrisEnChargeAssurance() != null;
    }

    @Override public String getEntityName() { return "Sinistre"; }
    @Override public Long getId(Sinistre s) { return s.getIdSinistre(); }

    @Override
    public void setFields(Sinistre existingEntity, Sinistre entity) {
        existingEntity.setDateSinistre(entity.getDateSinistre());
        existingEntity.setDescription(entity.getDescription());
        existingEntity.setCoutReparation(entity.getCoutReparation());
        existingEntity.setPrisEnChargeAssurance(entity.getPrisEnChargeAssurance());
        existingEntity.setReferenceAssurance(entity.getReferenceAssurance());
    }
}
