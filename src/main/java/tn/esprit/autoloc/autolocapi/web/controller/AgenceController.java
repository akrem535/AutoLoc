package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;

import java.util.List;

@Tag(name = "Gestion des Agences")
@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @Operation(description = "Récupérer toutes les agences de la base de données")
    @GetMapping("/retrieve-all-agences")
    public List<Agence> getAgences() {
        return agenceService.findAll();
    }

    @Operation(description = "Récupérer une agence par son identifiant")
    @GetMapping("/retrieve-agence/{agence-id}")
    public Agence retrieveAgence(@PathVariable("agence-id") Long agenceId) {
        return agenceService.findById(agenceId);
    }

    @Operation(description = "Ajouter une nouvelle agence")
    @PostMapping("/add-agence")
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.create(agence);
    }

    @Operation(description = "Modifier une agence existante")
    @PutMapping("/modify-agence")
    public Agence modifyAgence(@RequestBody Agence agence) {
        return agenceService.update(agence.getIdAgence(), agence);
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

    // http://localhost:8082/api/agences/ajouter-employes/{agence-id}
    @Operation(description = "Ajouter une liste d'employés à une agence")
    @PutMapping("/ajouter-employes/{agence-id}")
    public Agence ajouterEmployes(@PathVariable("agence-id") Long agenceId,
                                   @RequestBody List<Employe> employes) {
        return agenceService.ajouterEmployes(agenceId, employes);
    }
}
