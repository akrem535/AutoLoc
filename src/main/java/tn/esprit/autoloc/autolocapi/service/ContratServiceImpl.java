package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ContratServiceImpl extends GenericServiceImpl<Contrat, Long>
        implements IContratService {

    private final IContratRepository contratRepository;

    public ContratServiceImpl(IContratRepository repository) {
        super(repository);
        this.contratRepository = repository;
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
    public List<Contrat> findContratsSignesCetteAnnee() {
        LocalDateTime start = LocalDate.now().withDayOfYear(1).atStartOfDay();
        return contratRepository.findCreatedBetween(start, start.plusYears(1));
    }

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
