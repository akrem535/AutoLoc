package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IEntretienService;
import tn.esprit.autoloc.autolocapi.web.dto.EntretienDTO;
import tn.esprit.autoloc.autolocapi.web.dto.EntretienMapper;

import java.util.List;

@Tag(name = "Gestion des Entretiens")
@RestController
@RequestMapping("/entretiens")
@RequiredArgsConstructor
public class EntretienController {

    private final IEntretienService entretienService;
    private final EntretienMapper entretienMapper;

    @Operation(description = "Récupérer tous les entretiens de la base de données")
    @GetMapping("/retrieve-all-entretiens")
    public List<EntretienDTO> getEntretiens() {
        return entretienMapper.toDTOList(entretienService.findAll());
    }

    @Operation(description = "Récupérer un entretien par son identifiant")
    @GetMapping("/retrieve-entretien/{entretien-id}")
    public EntretienDTO retrieveEntretien(@PathVariable("entretien-id") Long entretienId) {
        return entretienMapper.toDTO(entretienService.findById(entretienId));
    }

    @Operation(description = "Ajouter un nouvel entretien")
    @PostMapping("/add-entretien")
    public EntretienDTO addEntretien(@Valid @RequestBody EntretienDTO entretienDTO) {
        return entretienMapper.toDTO(
                entretienService.create(entretienMapper.fromDTO(entretienDTO)));
    }

    @Operation(description = "Modifier un entretien existant")
    @PutMapping("/modify-entretien")
    public EntretienDTO modifyEntretien(@Valid @RequestBody EntretienDTO entretienDTO) {
        return entretienMapper.toDTO(
                entretienService.update(entretienDTO.getIdEntretien(),
                        entretienMapper.fromDTO(entretienDTO)));
    }

    @Operation(description = "Supprimer un entretien par son identifiant")
    @DeleteMapping("/remove-entretien/{entretien-id}")
    public void removeEntretien(@PathVariable("entretien-id") Long entretienId) {
        entretienService.deleteById(entretienId);
    }
}
