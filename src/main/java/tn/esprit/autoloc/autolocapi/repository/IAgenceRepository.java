package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.repository.dto.AgenceVehiculeCountDTO;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);

    @Query("SELECT new tn.esprit.autoloc.autolocapi.repository.dto.AgenceVehiculeCountDTO(" +
            "a.idAgence, a.nom, a.adresse, a.ville, a.telephone, a.email, a.effectif, " +
            "COUNT(v)) FROM Agence a LEFT JOIN a.vehicules v " +
            "GROUP BY a.idAgence, a.nom, a.adresse, a.ville, a.telephone, " +
            "a.email, a.effectif ORDER BY a.idAgence")
    List<AgenceVehiculeCountDTO> findAllWithVehicleCount();
}
