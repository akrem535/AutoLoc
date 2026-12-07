package tn.esprit.autoloc.autolocapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.exception.MultipleChoicesException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.dto.AgenceVehiculeCountDTO;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BasicAgenceServiceImpl implements IAgenceService {

    private static final String AGENCE_ENTITY_NAME = "Agence";

    private final IAgenceRepository agenceRepository;

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return Utils.isNotEmpty(agence.getNom())
            && Utils.isNotEmpty(agence.getVille())
            && Utils.isNotEmpty(agence.getAdresse());
    }

    @Override
    public Agence create(Agence agence) {
        if (agence.getIdAgence() != null) {
            throw new IllegalArgumentException("L'identifiant doit être nul pour une création");
        }
        if (!check(agence, true)) {
            throw new IllegalArgumentException("Les données de l'agence sont invalides");
        }
        return agenceRepository.save(agence);
    }

    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(AGENCE_ENTITY_NAME, String.valueOf(id)));
    }

    @Override
    public Agence findByNom(String nom) {
        List<Agence> agences = agenceRepository.findByNom(nom);
        if (agences.isEmpty()) {
            throw new ResourceNotFoundException(AGENCE_ENTITY_NAME, "nom", nom);
        }
        if (agences.size() > 1) {
            throw new MultipleChoicesException(AGENCE_ENTITY_NAME, "nom", nom);
        }
        return agences.get(0);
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
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence update(Long id, Agence agence) {
        Agence existing = agenceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(AGENCE_ENTITY_NAME, String.valueOf(id)));
        if (!check(agence, false)) {
            throw new IllegalArgumentException("Les données de l'agence sont invalides");
        }
        existing.setNom(agence.getNom());
        existing.setAdresse(agence.getAdresse());
        existing.setVille(agence.getVille());
        existing.setTelephone(agence.getTelephone());
        existing.setEmail(agence.getEmail());
        return agenceRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException(AGENCE_ENTITY_NAME, String.valueOf(id));
        }
        agenceRepository.deleteById(id);
    }

    @Override
    public boolean hasVehicules(Long id) {
        Agence agence = agenceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(AGENCE_ENTITY_NAME, String.valueOf(id)));
        return agence.getVehicules() != null && !agence.getVehicules().isEmpty();
    }

    @Override
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        throw new UnsupportedOperationException("Utiliser AgenceServiceImpl");
    }

    @Override
    public Agence ajouterEmployes(Long idAgence, List<Employe> employes) {
        throw new UnsupportedOperationException("Utiliser AgenceServiceImpl");
    }

    @Override
    public List<AgenceDTO> findAllDTO() {
        throw new UnsupportedOperationException("Utiliser AgenceServiceImpl");
    }

    @Override
    public AgenceDTO findByIdDTO(Long id) {
        throw new UnsupportedOperationException("Utiliser AgenceServiceImpl");
    }
}
