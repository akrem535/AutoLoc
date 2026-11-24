package tn.esprit.autoloc.autolocapi.web.dto;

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

    private Long idPaiement;
    private BigDecimal montant;
    private LocalDateTime datePaiement;
    private String modePaiement;
    private StatutPaiement statut;
    private String referenceTransaction;
    private Long idContrat;
}
