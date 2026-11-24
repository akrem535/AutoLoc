package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceDTO {

    @Positive(message = "L'identifiant de l'agence doit être positif.")
    private Long idAgence;

    @NotBlank(message = "Le nom de l'agence est obligatoire.")
    @Size(max = 100, message = "Le nom de l'agence ne doit pas dépasser 100 caractères.")
    private String nom;

    @NotBlank(message = "L'adresse de l'agence est obligatoire.")
    @Size(max = 200, message = "L'adresse ne doit pas dépasser 200 caractères.")
    private String adresse;

    @NotBlank(message = "La ville de l'agence est obligatoire.")
    @Size(max = 50, message = "La ville ne doit pas dépasser 50 caractères.")
    private String ville;

    @Size(max = 20, message = "Le téléphone ne doit pas dépasser 20 caractères.")
    private String telephone;

    @Email(message = "L'adresse e-mail de l'agence doit être valide.")
    @Size(max = 100, message = "L'adresse e-mail ne doit pas dépasser 100 caractères.")
    private String email;

    @PositiveOrZero(message = "L'effectif doit être positif ou nul.")
    private Integer effectif;
}
