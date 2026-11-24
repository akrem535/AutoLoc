package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.ISinistreService;
import tn.esprit.autoloc.autolocapi.web.dto.SinistreDTO;
import tn.esprit.autoloc.autolocapi.web.dto.SinistreMapper;

import java.util.List;

@Tag(name = "Gestion des Sinistres")
@RestController
@RequestMapping("/sinistres")
@RequiredArgsConstructor
public class SinistreController {

    private final ISinistreService sinistreService;
    private final SinistreMapper sinistreMapper;

    @Operation(description = "Récupérer tous les sinistres de la base de données")
    @GetMapping("/retrieve-all-sinistres")
    public List<SinistreDTO> getSinistres() {
        return sinistreMapper.toDTOList(sinistreService.findAll());
    }

    @Operation(description = "Récupérer un sinistre par son identifiant")
    @GetMapping("/retrieve-sinistre/{sinistre-id}")
    public SinistreDTO retrieveSinistre(@PathVariable("sinistre-id") Long sinistreId) {
        return sinistreMapper.toDTO(sinistreService.findById(sinistreId));
    }

    @Operation(description = "Ajouter un nouveau sinistre")
    @PostMapping("/add-sinistre")
    public SinistreDTO addSinistre(@Valid @RequestBody SinistreDTO sinistreDTO) {
        return sinistreMapper.toDTO(sinistreService.create(sinistreMapper.fromDTO(sinistreDTO)));
    }

    @Operation(description = "Modifier un sinistre existant")
    @PutMapping("/modify-sinistre")
    public SinistreDTO modifySinistre(@Valid @RequestBody SinistreDTO sinistreDTO) {
        return sinistreMapper.toDTO(
                sinistreService.update(sinistreDTO.getIdSinistre(),
                        sinistreMapper.fromDTO(sinistreDTO)));
    }

    @Operation(description = "Supprimer un sinistre par son identifiant")
    @DeleteMapping("/remove-sinistre/{sinistre-id}")
    public void removeSinistre(@PathVariable("sinistre-id") Long sinistreId) {
        sinistreService.deleteById(sinistreId);
    }
}
