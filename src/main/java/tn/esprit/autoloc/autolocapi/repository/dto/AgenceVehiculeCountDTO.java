package tn.esprit.autoloc.autolocapi.repository.dto;

public record AgenceVehiculeCountDTO(
        Long idAgence,
        String nom,
        String adresse,
        String ville,
        String telephone,
        String email,
        Integer effectif,
        Long nombreVehicules) {
}