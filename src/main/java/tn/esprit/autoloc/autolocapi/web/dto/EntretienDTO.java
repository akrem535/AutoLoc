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
import tn.esprit.autoloc.autolocapi.domain.TypeEntretien;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EntretienDTO {

    @Positive(message = "L'identifiant de l'entretien doit être positif.")
    private Long idEntretien;

    @NotNull(message = "Le type d'entretien est obligatoire.")
    private TypeEntretien type;

    @NotNull(message = "La date de l'entretien est obligatoire.")
    private LocalDate dateEntretien;

    @NotNull(message = "Le coût de l'entretien est obligatoire.")
    @DecimalMin(value = "0.00", message = "Le coût de l'entretien doit être positif ou nul.")
    @Digits(integer = 8, fraction = 2, message = "Le coût doit avoir au maximum 8 chiffres entiers et 2 décimales.")
    private BigDecimal cout;

    @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères.")
    private String description;

    @NotBlank(message = "Le prestataire est obligatoire.")
    @Size(max = 100, message = "Le prestataire ne doit pas dépasser 100 caractères.")
    private String prestataire;

    private LocalDate prochaineEcheance;

    @NotNull(message = "L'identifiant du véhicule est obligatoire.")
    @Positive(message = "L'identifiant du véhicule doit être positif.")
    private Long idVehicule;
}
