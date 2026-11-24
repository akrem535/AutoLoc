package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {

    @Positive(message = "L'identifiant de la réservation doit être positif.")
    private Long idReservation;

    @NotNull(message = "La date de début de la réservation est obligatoire.")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin de la réservation est obligatoire.")
    private LocalDate dateFin;

    @NotNull(message = "Le montant total de la réservation est obligatoire.")
    @DecimalMin(value = "0.01", message = "Le montant total doit être supérieur à zéro.")
    @Digits(integer = 8, fraction = 2, message = "Le montant total doit avoir au maximum 8 chiffres entiers et 2 décimales.")
    private BigDecimal montantTotal;

    @NotNull(message = "Le statut de la réservation est obligatoire.")
    private StatutReservation statut;

    private LocalDateTime dateCreation;

    @NotNull(message = "L'identifiant du véhicule est obligatoire.")
    @Positive(message = "L'identifiant du véhicule doit être positif.")
    private Long idVehicule;

    @NotNull(message = "L'identifiant du client est obligatoire.")
    @Positive(message = "L'identifiant du client doit être positif.")
    private Long idClient;

    @Positive(message = "L'identifiant du contrat doit être positif.")
    private Long idContrat;
}
