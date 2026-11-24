package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.autolocapi.domain.StatutContrat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratDTO {

    @Positive(message = "L'identifiant du contrat doit être positif.")
    private Long idContrat;

    @NotBlank(message = "Le numéro du contrat est obligatoire.")
    @Size(max = 30, message = "Le numéro du contrat ne doit pas dépasser 30 caractères.")
    private String numeroContrat;

    @NotNull(message = "La date de début du contrat est obligatoire.")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin du contrat est obligatoire.")
    private LocalDate dateFin;

    @DecimalMin(value = "0.00", message = "Le kilométrage de départ doit être positif ou nul.")
    @Digits(integer = 8, fraction = 2, message = "Le kilométrage de départ doit avoir au maximum 8 chiffres entiers et 2 décimales.")
    private BigDecimal kilometrageDepart;

    @DecimalMin(value = "0.00", message = "Le kilométrage de retour doit être positif ou nul.")
    @Digits(integer = 8, fraction = 2, message = "Le kilométrage de retour doit avoir au maximum 8 chiffres entiers et 2 décimales.")
    private BigDecimal kilometrageRetour;

    @NotNull(message = "Le montant total du contrat est obligatoire.")
    @DecimalMin(value = "0.00", message = "Le montant total du contrat doit être positif ou nul.")
    @Digits(integer = 8, fraction = 2, message = "Le montant total doit avoir au maximum 8 chiffres entiers et 2 décimales.")
    private BigDecimal montantTotal;

    @NotNull(message = "Le statut du contrat est obligatoire.")
    private StatutContrat statut;

    private LocalDateTime dateCreation;
}
