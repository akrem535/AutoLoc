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
import tn.esprit.autoloc.autolocapi.domain.StatutPaiement;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaiementDTO {

    @Positive(message = "L'identifiant du paiement doit être positif.")
    private Long idPaiement;

    @NotNull(message = "Le montant du paiement est obligatoire.")
    @DecimalMin(value = "0.01", message = "Le montant du paiement doit être supérieur à zéro.")
    @Digits(integer = 8, fraction = 2, message = "Le montant doit avoir au maximum 8 chiffres entiers et 2 décimales.")
    private BigDecimal montant;

    @NotNull(message = "La date du paiement est obligatoire.")
    private LocalDateTime datePaiement;

    @NotBlank(message = "Le mode de paiement est obligatoire.")
    @Size(max = 30, message = "Le mode de paiement ne doit pas dépasser 30 caractères.")
    private String modePaiement;

    @NotNull(message = "Le statut du paiement est obligatoire.")
    private StatutPaiement statut;

    @Size(max = 100, message = "La référence de transaction ne doit pas dépasser 100 caractères.")
    private String referenceTransaction;

    @NotNull(message = "L'identifiant du contrat est obligatoire.")
    @Positive(message = "L'identifiant du contrat doit être positif.")
    private Long idContrat;
}
