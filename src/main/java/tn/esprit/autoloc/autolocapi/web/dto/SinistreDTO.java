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

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SinistreDTO {

    @Positive(message = "L'identifiant du sinistre doit être positif.")
    private Long idSinistre;

    @NotNull(message = "La date du sinistre est obligatoire.")
    private LocalDate dateSinistre;

    @NotBlank(message = "La description du sinistre est obligatoire.")
    @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères.")
    private String description;

    @NotNull(message = "Le coût de réparation est obligatoire.")
    @DecimalMin(value = "0.00", message = "Le coût de réparation doit être positif ou nul.")
    @Digits(integer = 8, fraction = 2, message = "Le coût de réparation doit avoir au maximum 8 chiffres entiers et 2 décimales.")
    private BigDecimal coutReparation;

    @NotNull(message = "La prise en charge par l'assurance doit être précisée.")
    private Boolean prisEnChargeAssurance;

    @Size(max = 50, message = "La référence d'assurance ne doit pas dépasser 50 caractères.")
    private String referenceAssurance;

    @NotNull(message = "L'identifiant du véhicule est obligatoire.")
    @Positive(message = "L'identifiant du véhicule doit être positif.")
    private Long idVehicule;
}
