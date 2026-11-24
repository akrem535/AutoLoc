package tn.esprit.autoloc.autolocapi.web.dto;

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

    private Long idContrat;
    private String numeroContrat;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal kilometrageDepart;
    private BigDecimal kilometrageRetour;
    private BigDecimal montantTotal;
    private StatutContrat statut;
    private LocalDateTime dateCreation;
}
