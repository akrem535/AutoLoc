package tn.esprit.autoloc.autolocapi.web.dto;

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

    private Long idSinistre;
    private LocalDate dateSinistre;
    private String description;
    private BigDecimal coutReparation;
    private Boolean prisEnChargeAssurance;
    private String referenceAssurance;
    private Long idVehicule;
}
