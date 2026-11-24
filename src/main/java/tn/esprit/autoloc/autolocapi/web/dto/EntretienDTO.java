package tn.esprit.autoloc.autolocapi.web.dto;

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

    private Long idEntretien;
    private TypeEntretien type;
    private LocalDate dateEntretien;
    private BigDecimal cout;
    private String description;
    private String prestataire;
    private LocalDate prochaineEcheance;
    private Long idVehicule;
}
