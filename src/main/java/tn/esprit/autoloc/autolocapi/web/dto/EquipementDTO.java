package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipementDTO {

    @Positive(message = "L'identifiant de l'équipement doit être positif.")
    private Long idEquipement;

    @NotBlank(message = "Le nom de l'équipement est obligatoire.")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères.")
    private String nom;

    @Size(max = 100, message = "Le libellé ne doit pas dépasser 100 caractères.")
    private String libelle;

    @Size(max = 300, message = "La description ne doit pas dépasser 300 caractères.")
    private String description;
}
