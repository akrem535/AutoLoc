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
public class EmployeDTO {

    private Long idEmploye;
    private String nom;
    private String prenom;
    private String cin;
    private String email;
    private String telephone;
    private String poste;
    private LocalDate dateEmbauche;
    private BigDecimal salaire;
    private Long idAgence;
}
