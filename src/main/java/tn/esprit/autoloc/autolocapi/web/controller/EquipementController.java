package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IEquipementService;
import tn.esprit.autoloc.autolocapi.web.dto.EquipementDTO;
import tn.esprit.autoloc.autolocapi.web.dto.EquipementMapper;

import java.util.List;

@Tag(name = "Gestion des Equipements")
@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipementService equipementService;
    private final EquipementMapper equipementMapper;

    @Operation(description = "Récupérer tous les équipements")
    @GetMapping("/retrieve-all-equipements")
    public List<EquipementDTO> getEquipements() {
        return equipementMapper.toDTOList(equipementService.findAll());
    }

    @Operation(description = "Récupérer un équipement par son identifiant")
    @GetMapping("/retrieve-equipement/{id}")
    public EquipementDTO retrieveEquipement(@PathVariable Long id) {
        return equipementMapper.toDTO(equipementService.findById(id));
    }

    @Operation(description = "Ajouter un équipement")
    @PostMapping("/add-equipement")
    public EquipementDTO addEquipement(@Valid @RequestBody EquipementDTO equipementDTO) {
        return equipementMapper.toDTO(
                equipementService.create(equipementMapper.fromDTO(equipementDTO)));
    }

    @Operation(description = "Modifier un équipement")
    @PutMapping("/modify-equipement")
    public EquipementDTO modifyEquipement(@Valid @RequestBody EquipementDTO equipementDTO) {
        return equipementMapper.toDTO(
                equipementService.update(equipementDTO.getIdEquipement(),
                        equipementMapper.fromDTO(equipementDTO)));
    }

    @Operation(description = "Supprimer un équipement")
    @DeleteMapping("/remove-equipement/{id}")
    public void removeEquipement(@PathVariable Long id) {
        equipementService.deleteById(id);
    }
}
