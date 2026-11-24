package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IPaiementService;
import tn.esprit.autoloc.autolocapi.web.dto.PaiementDTO;
import tn.esprit.autoloc.autolocapi.web.dto.PaiementMapper;

import java.util.List;

@Tag(name = "Gestion des Paiements")
@RestController
@RequestMapping("/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final IPaiementService paiementService;
    private final PaiementMapper paiementMapper;

    @Operation(description = "Récupérer tous les paiements de la base de données")
    @GetMapping("/retrieve-all-paiements")
    public List<PaiementDTO> getPaiements() {
        return paiementMapper.toDTOList(paiementService.findAll());
    }

    @Operation(description = "Récupérer un paiement par son identifiant")
    @GetMapping("/retrieve-paiement/{paiement-id}")
    public PaiementDTO retrievePaiement(@PathVariable("paiement-id") Long paiementId) {
        return paiementMapper.toDTO(paiementService.findById(paiementId));
    }
}
