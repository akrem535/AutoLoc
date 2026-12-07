package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDTO;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Gestion des Véhicules")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @Operation(summary = "Récupérer tous les véhicules")
    @GetMapping
    public List<VehiculeDTO> getVehicules() {
        return vehiculeMapper.toDTOList(vehiculeService.findAll());
    }

    @Operation(summary = "Récupérer les véhicules au tarif journalier supérieur ou égal au seuil")
    @PostMapping({"/findByTarifJournalier", "/tarif-journalier"})
    public List<VehiculeDTO> findByTarifJournalier(
            @RequestParam("minimum") BigDecimal minimum) {
        return vehiculeMapper.toDTOList(
                vehiculeService.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(
                        minimum));
    }

    @Operation(summary = "Récupérer un véhicule par son id")
    @GetMapping("/{id}")
    public VehiculeDTO retrieveVehicule(@PathVariable Long id) {
        return vehiculeMapper.toDTO(vehiculeService.findById(id));
    }

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO vehiculeDTO) {
        return vehiculeMapper.toDTO(vehiculeService.create(vehiculeMapper.fromDTO(vehiculeDTO)));
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping("/{id}")
    public VehiculeDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeDTO vehiculeDTO) {
        return vehiculeMapper.toDTO(
                vehiculeService.update(id, vehiculeMapper.fromDTO(vehiculeDTO)));
    }

    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Désaffecter un véhicule de son agence")
    @PutMapping("/desaffecte/{id}")
    public VehiculeDTO desaffecte(@PathVariable Long id) {
        return vehiculeMapper.toDTO(vehiculeService.desaffecte(id));
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("/affecte/{id}/{idAgence}")
    public VehiculeDTO affecte(@PathVariable Long id, @PathVariable Long idAgence) {
        return vehiculeMapper.toDTO(vehiculeService.affecte(id, idAgence));
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("/affecte-equipement/{id}/{idEquipement}")
    public VehiculeDTO affecteEquipement(@PathVariable Long id, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDTO(vehiculeService.affecteEquipement(id, idEquipement));
    }

    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @PutMapping("/desaffecte-equipement/{id}/{idEquipement}")
    public VehiculeDTO desaffecteEquipement(@PathVariable Long id, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDTO(vehiculeService.desaffecteEquipement(id, idEquipement));
    }
}
