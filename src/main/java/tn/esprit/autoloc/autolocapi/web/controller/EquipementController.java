package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.service.IEquipementService;

import java.util.List;

@Tag(name = "Gestion des Equipements")
@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipementService equipementService;

    @Operation(description = "Récupérer tous les équipements")
    @GetMapping("/retrieve-all-equipements")
    public List<Equipement> getEquipements() {
        return equipementService.findAll();
    }

    @Operation(description = "Récupérer un équipement par son identifiant")
    @GetMapping("/retrieve-equipement/{id}")
    public Equipement retrieveEquipement(@PathVariable Long id) {
        return equipementService.findById(id);
    }

    @Operation(description = "Ajouter un équipement")
    @PostMapping("/add-equipement")
    public Equipement addEquipement(@RequestBody Equipement equipement) {
        return equipementService.create(equipement);
    }

    @Operation(description = "Modifier un équipement")
    @PutMapping("/modify-equipement")
    public Equipement modifyEquipement(@RequestBody Equipement equipement) {
        return equipementService.update(equipement.getIdEquipement(), equipement);
    }

    @Operation(description = "Supprimer un équipement")
    @DeleteMapping("/remove-equipement/{id}")
    public void removeEquipement(@PathVariable Long id) {
        equipementService.deleteById(id);
    }
}
