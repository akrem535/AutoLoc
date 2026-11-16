package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;

@Service
public class ContratServiceImpl extends GenericServiceImpl<Contrat, Long>
        implements IContratService {

    public ContratServiceImpl(IContratRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Contrat c, boolean isNew) {
        return Utils.isNotEmpty(c.getNumeroContrat())
            && c.getDateDebut() != null
            && c.getDateFin() != null
            && c.getMontantTotal() != null
            && c.getStatut() != null;
    }

    @Override public String getEntityName() { return "Contrat"; }
    @Override public Long getId(Contrat c) { return c.getIdContrat(); }

    @Override
    public void setFields(Contrat existingEntity, Contrat entity) {
        existingEntity.setNumeroContrat(entity.getNumeroContrat());
        existingEntity.setDateDebut(entity.getDateDebut());
        existingEntity.setDateFin(entity.getDateFin());
        existingEntity.setKilometrageDepart(entity.getKilometrageDepart());
        existingEntity.setKilometrageRetour(entity.getKilometrageRetour());
        existingEntity.setMontantTotal(entity.getMontantTotal());
        existingEntity.setStatut(entity.getStatut());
    }
}
