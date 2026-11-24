package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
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
public class EmployeDTO {

    @Positive(message = "L'identifiant de l'employé doit être positif.")
    private Long idEmploye;

    @NotBlank(message = "Le nom de l'employé est obligatoire.")
    @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères.")
    private String nom;

    @NotBlank(message = "Le prénom de l'employé est obligatoire.")
    @Size(max = 50, message = "Le prénom ne doit pas dépasser 50 caractères.")
    private String prenom;

    @NotBlank(message = "Le CIN de l'employé est obligatoire.")
    @Size(max = 20, message = "Le CIN ne doit pas dépasser 20 caractères.")
    private String cin;

    @NotBlank(message = "L'adresse e-mail de l'employé est obligatoire.")
    @Email(message = "L'adresse e-mail de l'employé doit être valide.")
    @Size(max = 100, message = "L'adresse e-mail ne doit pas dépasser 100 caractères.")
    private String email;

    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères.")
    private String telephone;

    @NotBlank(message = "Le poste de l'employé est obligatoire.")
    @Size(max = 50, message = "Le poste ne doit pas dépasser 50 caractères.")
    private String poste;

    @NotNull(message = "La date d'embauche est obligatoire.")
    @PastOrPresent(message = "La date d'embauche ne peut pas être dans le futur.")
    private LocalDate dateEmbauche;

    @NotNull(message = "Le salaire est obligatoire.")
    @DecimalMin(value = "0.01", message = "Le salaire doit être supérieur à zéro.")
    @Digits(integer = 8, fraction = 2, message = "Le salaire doit avoir au maximum 8 chiffres entiers et 2 décimales.")
    private BigDecimal salaire;

    @Positive(message = "L'identifiant de l'agence doit être positif.")
    private Long idAgence;
}
