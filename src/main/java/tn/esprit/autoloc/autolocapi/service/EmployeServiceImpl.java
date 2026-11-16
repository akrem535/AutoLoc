package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.repository.IEmployeRepository;

@Service
public class EmployeServiceImpl extends GenericServiceImpl<Employe, Long>
        implements IEmployeService {

    public EmployeServiceImpl(IEmployeRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Employe e, boolean isNew) {
        return Utils.isNotEmpty(e.getNom())
            && Utils.isNotEmpty(e.getPrenom())
            && Utils.isNotEmpty(e.getCin())
            && Utils.isNotEmpty(e.getEmail())
            && Utils.isNotEmpty(e.getPoste())
            && e.getDateEmbauche() != null
            && e.getSalaire() != null;
    }

    @Override public String getEntityName() { return "Employe"; }
    @Override public Long getId(Employe e) { return e.getIdEmploye(); }

    @Override
    public void setFields(Employe existingEntity, Employe entity) {
        existingEntity.setNom(entity.getNom());
        existingEntity.setPrenom(entity.getPrenom());
        existingEntity.setCin(entity.getCin());
        existingEntity.setEmail(entity.getEmail());
        existingEntity.setTelephone(entity.getTelephone());
        existingEntity.setPoste(entity.getPoste());
        existingEntity.setDateEmbauche(entity.getDateEmbauche());
        existingEntity.setSalaire(entity.getSalaire());
    }
}
