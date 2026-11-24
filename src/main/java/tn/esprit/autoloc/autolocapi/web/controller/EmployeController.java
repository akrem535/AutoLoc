package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IEmployeService;
import tn.esprit.autoloc.autolocapi.web.dto.EmployeDTO;
import tn.esprit.autoloc.autolocapi.web.dto.EmployeMapper;

import java.util.List;

@Tag(name = "Gestion des Employés")
@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final IEmployeService employeService;
    private final EmployeMapper employeMapper;

    @Operation(description = "Récupérer tous les employés de la base de données")
    @GetMapping("/retrieve-all-employes")
    public List<EmployeDTO> getEmployes() {
        return employeMapper.toDTOList(employeService.findAll());
    }

    @Operation(description = "Récupérer un employé par son identifiant")
    @GetMapping("/retrieve-employe/{employe-id}")
    public EmployeDTO retrieveEmploye(@PathVariable("employe-id") Long employeId) {
        return employeMapper.toDTO(employeService.findById(employeId));
    }

    @Operation(description = "Ajouter un nouvel employé")
    @PostMapping("/add-employe")
    public EmployeDTO addEmploye(@Valid @RequestBody EmployeDTO employeDTO) {
        return employeMapper.toDTO(employeService.create(employeMapper.fromDTO(employeDTO)));
    }

    @Operation(description = "Modifier un employé existant")
    @PutMapping("/modify-employe")
    public EmployeDTO modifyEmploye(@Valid @RequestBody EmployeDTO employeDTO) {
        return employeMapper.toDTO(
                employeService.update(employeDTO.getIdEmploye(), employeMapper.fromDTO(employeDTO)));
    }

    @Operation(description = "Supprimer un employé par son identifiant")
    @DeleteMapping("/remove-employe/{employe-id}")
    public void removeEmploye(@PathVariable("employe-id") Long employeId) {
        employeService.deleteById(employeId);
    }
}
