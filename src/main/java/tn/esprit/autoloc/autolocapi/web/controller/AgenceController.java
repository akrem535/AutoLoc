package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceMapper;

import java.util.List;

@Tag(name = "Gestion des Agences")
@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;
    private final AgenceMapper agenceMapper;

    @Operation(summary = "Lister les agences")
    @GetMapping
    public List<AgenceDTO> findAll() { return agenceService.findAllDTO(); }

    @Operation(summary = "Consulter une agence")
    @GetMapping("/{id}")
    public AgenceDTO findById(@PathVariable Long id) { return agenceService.findByIdDTO(id); }

    @Operation(description = "Ajouter une nouvelle agence")
    @PostMapping("/add-agence")
    public AgenceDTO addAgence(@Valid @RequestBody AgenceDTO agenceDTO) {
        return agenceMapper.toDTO(agenceService.create(agenceMapper.fromDTO(agenceDTO)));
    }

    @Operation(description = "Modifier une agence existante")
    @PutMapping("/modify-agence")
    public AgenceDTO modifyAgence(@Valid @RequestBody AgenceDTO agenceDTO) {
        Agence agence = agenceMapper.fromDTO(agenceDTO);
        return agenceMapper.toDTO(agenceService.update(agence.getIdAgence(), agence));
    }

    @Operation(description = "Supprimer une agence par son identifiant")
    @DeleteMapping("/remove-agence/{agence-id}")
    public void removeAgence(@PathVariable("agence-id") Long agenceId) {
        agenceService.deleteById(agenceId);
    }

    @Operation(description = "Simuler le tarif total d'une agence selon le nombre de jours et l'offre")
    @GetMapping("/simuler/{agence-id}")
    public String simuler(@PathVariable("agence-id") Long agenceId,
                          @RequestParam int nbJours,
                          @RequestParam VehiculeOffre offre) {
        Agence agence = agenceService.findById(agenceId);
        return agenceService.simuler(agence, nbJours, offre);
    }

    @Operation(description = "Ajouter une liste d'employés à une agence")
    @PutMapping("/ajouter-employes/{agence-id}")
    public AgenceDTO ajouterEmployes(@PathVariable("agence-id") Long agenceId,
                                     @RequestBody List<Employe> employes) {
        return agenceMapper.toDTO(agenceService.ajouterEmployes(agenceId, employes));
    }
}
