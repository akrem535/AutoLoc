package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;

import java.util.List;

@Tag(name = "Gestion des Véhicules")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Récupérer tous les véhicules")
    @GetMapping
    public List<Vehicule> getVehicules() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Récupérer un véhicule par son id")
    @GetMapping("/{id}")
    public Vehicule retrieveVehicule(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.create(vehicule);
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    // http://localhost:8082/api/vehicules/desaffecte/{id}
    @PutMapping("/desaffecte/{id}")
    public Vehicule desaffecte(@PathVariable Long id) {
        return vehiculeService.desaffecte(id);
    }

    // http://localhost:8082/api/vehicules/affecte/{id}/{idAgence}
    @PutMapping("/affecte/{id}/{idAgence}")
    public Vehicule affecte(@PathVariable Long id, @PathVariable Long idAgence) {
        return vehiculeService.affecte(id, idAgence);
    }

    // http://localhost:8082/api/vehicules/affecte-equipement/{id}/{idEquipement}
    @PutMapping("/affecte-equipement/{id}/{idEquipement}")
    public Vehicule affecteEquipement(@PathVariable Long id, @PathVariable Long idEquipement) {
        return vehiculeService.affecteEquipement(id, idEquipement);
    }

    // http://localhost:8082/api/vehicules/desaffecte-equipement/{id}/{idEquipement}
    @PutMapping("/desaffecte-equipement/{id}/{idEquipement}")
    public Vehicule desaffecteEquipement(@PathVariable Long id, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecteEquipement(id, idEquipement);
    }
}
