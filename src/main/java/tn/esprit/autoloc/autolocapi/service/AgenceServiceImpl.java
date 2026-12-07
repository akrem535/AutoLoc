package tn.esprit.autoloc.autolocapi.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.exception.MultipleChoicesException;
import tn.esprit.autoloc.autolocapi.io.ISimuler;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.dto.AgenceVehiculeCountDTO;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceMapper;

import java.util.List;

@Service
@Primary
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long>
        implements IAgenceService, ISimuler {

    private final IVehiculeService vehiculeService;
    private final IEmployeService employeService;
    private final AgenceMapper agenceMapper;
    private final IAgenceRepository agenceRepository;

    public AgenceServiceImpl(IAgenceRepository repository,
                              IVehiculeService vehiculeService,
                              IEmployeService employeService,
                              AgenceMapper agenceMapper) {
        super(repository);
        this.vehiculeService = vehiculeService;
        this.employeService = employeService;
        this.agenceMapper = agenceMapper;
        this.agenceRepository = repository;
    }

    @Override
    public String getEntityName() { return "Agence"; }

    @Override
    public Long getId(Agence entity) { return entity.getIdAgence(); }

    @Override
    public void setFields(Agence existingEntity, Agence entity) {
        existingEntity.setNom(entity.getNom());
        existingEntity.setVille(entity.getVille());
        existingEntity.setAdresse(entity.getAdresse());
        existingEntity.setTelephone(entity.getTelephone());
        existingEntity.setEmail(entity.getEmail());
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return Utils.isNotEmpty(agence.getNom())
                && Utils.isNotEmpty(agence.getVille())
                && Utils.isNotEmpty(agence.getAdresse());
    }

    @Override
    public List<AgenceDTO> findAllDTO() {
        return agenceMapper.toDTOList(repository.findAll());
    }

    @Override
    public AgenceDTO findByIdDTO(Long id) {
        return agenceMapper.toDTO(super.findById(id));
    }

    @Override
    public Agence findByNom(String nom) {
        var list = agenceRepository.findByNom(nom);
        if (list.isEmpty()) {
            throw new ResourceNotFoundException(getEntityName(), "Nom", nom);
        }
        if (list.size() > 1) {
            throw new MultipleChoicesException(getEntityName(), "Nom", nom);
        }
        return list.get(0);
    }

    @Override
    public List<Agence> findByAdresseContaining(String adresse) {
        return agenceRepository.findByAdresseContaining(adresse);
    }

    @Override
    public List<AgenceVehiculeCountDTO> findAllWithVehicleCount() {
        return agenceRepository.findAllWithVehicleCount();
    }

    @Override
    public boolean hasVehicules(Long id) {
        Agence agence = super.findById(id);
        return agence.getVehicules() != null
                && !agence.getVehicules().isEmpty();
    }

    @Override
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        StringBuilder rapport = new StringBuilder();
        rapport.append("Id: ").append(agence.getIdAgence())
                .append(", Nom: ").append(agence.getNom())
                .append(", Telephone: ").append(agence.getTelephone());

        double total = 0;
        if (agence.getVehicules() != null) {
            for (Vehicule vehicule : agence.getVehicules()) {
                total += vehiculeService.calculTarif(vehicule, nbJours, offre);
            }
        }
        rapport.append("\nTotal: ").append(total);
        return rapport.toString();
    }

    @Override
    public Agence ajouterEmployes(Long idAgence, List<Employe> employes) {
        Agence agence = super.findById(idAgence);

        for (Employe employe : employes) {
            employe.assignAgence(agence);
            employeService.create(employe);
        }

        int effectifActuel = agence.getEffectif() != null ? agence.getEffectif() : 0;
        agence.setEffectif(effectifActuel + employes.size());

        return repository.save(agence);
    }
}
