package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {

    @Positive(message = "L'identifiant du client doit être positif.")
    private Long idClient;

    @NotBlank(message = "Le nom du client est obligatoire.")
    @Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères.")
    private String nom;

    @NotBlank(message = "Le prénom du client est obligatoire.")
    @Size(max = 50, message = "Le prénom ne doit pas dépasser 50 caractères.")
    private String prenom;

    @NotBlank(message = "Le CIN du client est obligatoire.")
    @Size(max = 20, message = "Le CIN ne doit pas dépasser 20 caractères.")
    private String cin;

    @NotBlank(message = "L'adresse e-mail du client est obligatoire.")
    @Email(message = "L'adresse e-mail du client doit être valide.")
    @Size(max = 100, message = "L'adresse e-mail ne doit pas dépasser 100 caractères.")
    private String email;

    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères.")
    private String telephone;

    @Size(max = 200, message = "L'adresse ne doit pas dépasser 200 caractères.")
    private String adresse;

    @NotNull(message = "La date de naissance est obligatoire.")
    @Past(message = "La date de naissance doit être dans le passé.")
    private LocalDate dateNaissance;

    @NotBlank(message = "Le numéro de permis est obligatoire.")
    @Size(max = 30, message = "Le numéro de permis ne doit pas dépasser 30 caractères.")
    private String numeroPermis;

    @NotNull(message = "La date d'expiration du permis est obligatoire.")
    @FutureOrPresent(message = "Le permis doit être valide jusqu'à aujourd'hui au minimum.")
    private LocalDate dateExpirationPermis;
}
