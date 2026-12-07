package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.repository.dto.AgenceVehiculeCountDTO;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDTO;

import java.util.List;

public interface IAgenceService extends IGenericService<Agence, Long> {

    boolean hasVehicules(Long id);

    String simuler(Agence agence, int nbJours, VehiculeOffre offre);

    Agence ajouterEmployes(Long idAgence, List<Employe> employes);

    List<AgenceDTO> findAllDTO();

    AgenceDTO findByIdDTO(Long id);

    Agence findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);

    List<AgenceVehiculeCountDTO> findAllWithVehicleCount();
}
