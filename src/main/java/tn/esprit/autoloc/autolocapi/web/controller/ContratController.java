package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IContratService;
import tn.esprit.autoloc.autolocapi.web.dto.ContratDTO;
import tn.esprit.autoloc.autolocapi.web.dto.ContratMapper;

import java.util.List;

@Tag(name = "Gestion des Contrats")
@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;
    private final ContratMapper contratMapper;

    @Operation(description = "Récupérer tous les contrats de la base de données")
    @GetMapping("/retrieve-all-contrats")
    public List<ContratDTO> getContrats() {
        return contratMapper.toDTOList(contratService.findAll());
    }

    @Operation(description = "Récupérer un contrat par son identifiant")
    @GetMapping("/retrieve-contrat/{contrat-id}")
    public ContratDTO retrieveContrat(@PathVariable("contrat-id") Long contratId) {
        return contratMapper.toDTO(contratService.findById(contratId));
    }

    @Operation(description = "Ajouter un nouveau contrat")
    @PostMapping("/add-contrat")
    public ContratDTO addContrat(@Valid @RequestBody ContratDTO contratDTO) {
        return contratMapper.toDTO(contratService.create(contratMapper.fromDTO(contratDTO)));
    }

    @Operation(description = "Modifier un contrat existant")
    @PutMapping("/modify-contrat")
    public ContratDTO modifyContrat(@Valid @RequestBody ContratDTO contratDTO) {
        return contratMapper.toDTO(
                contratService.update(contratDTO.getIdContrat(), contratMapper.fromDTO(contratDTO)));
    }

    @Operation(description = "Supprimer un contrat par son identifiant")
    @DeleteMapping("/remove-contrat/{contrat-id}")
    public void removeContrat(@PathVariable("contrat-id") Long contratId) {
        contratService.deleteById(contratId);
    }
}
