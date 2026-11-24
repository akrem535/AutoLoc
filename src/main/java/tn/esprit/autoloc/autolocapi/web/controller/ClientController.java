package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IClientService;
import tn.esprit.autoloc.autolocapi.web.dto.ClientDTO;
import tn.esprit.autoloc.autolocapi.web.dto.ClientMapper;

import java.util.List;

@Tag(name = "Gestion des Clients")
@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;
    private final ClientMapper clientMapper;

    @Operation(description = "Récupérer tous les clients de la base de données")
    @GetMapping("/retrieve-all-clients")
    public List<ClientDTO> getClients() {
        return clientMapper.toDTOList(clientService.findAll());
    }

    @Operation(description = "Récupérer un client par son identifiant")
    @GetMapping("/retrieve-client/{client-id}")
    public ClientDTO retrieveClient(@PathVariable("client-id") Long clientId) {
        return clientMapper.toDTO(clientService.findById(clientId));
    }

    @Operation(description = "Ajouter un nouveau client")
    @PostMapping("/add-client")
    public ClientDTO addClient(@Valid @RequestBody ClientDTO clientDTO) {
        return clientMapper.toDTO(clientService.create(clientMapper.fromDTO(clientDTO)));
    }

    @Operation(description = "Modifier un client existant")
    @PutMapping("/modify-client")
    public ClientDTO modifyClient(@Valid @RequestBody ClientDTO clientDTO) {
        return clientMapper.toDTO(
                clientService.update(clientDTO.getIdClient(), clientMapper.fromDTO(clientDTO)));
    }

    @Operation(description = "Supprimer un client par son identifiant")
    @DeleteMapping("/remove-client/{client-id}")
    public void removeClient(@PathVariable("client-id") Long clientId) {
        clientService.deleteById(clientId);
    }
}
