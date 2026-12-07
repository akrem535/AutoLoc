package tn.esprit.autoloc.autolocapi.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.dto.AgenceVehiculeCountDTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:agence-test",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect"
})
class IAgenceRepositoryTest {

    @Autowired
    private IAgenceRepository agenceRepository;
    @Autowired
    private IVehiculeRepository vehiculeRepository;

    @Test
    void findByAdresseContaining_shouldReturnOnlyAddressesWithFragment() {
        agenceRepository.saveAll(List.of(
                agence("Agence A", "1 Rue de la Paix"),
                agence("Agence B", "Avenue du Lac"),
                agence("Agence C", "5 Boulevard de la Paix")));

        List<Agence> result = agenceRepository.findByAdresseContaining("Paix");

        assertEquals(Set.of("Agence A", "Agence C"),
                result.stream().map(Agence::getNom).collect(Collectors.toSet()));
        assertTrue(agenceRepository.findByAdresseContaining("introuvable").isEmpty());
    }

    @Test
    void findAllWithVehicleCount_shouldIncludeAgencesWithAndWithoutVehicles() {
        Agence withVehicles = agence("Agence A", "1 Rue A");
        withVehicles.setEffectif(3);
        Agence withoutVehicles = agence("Agence B", "2 Rue B");
        agenceRepository.saveAll(List.of(withVehicles, withoutVehicles));
        vehiculeRepository.saveAll(List.of(
                vehicule("TU-AGENCE-1", withVehicles),
                vehicule("TU-AGENCE-2", withVehicles)));

        List<AgenceVehiculeCountDTO> results = agenceRepository.findAllWithVehicleCount();

        assertEquals(2, results.size());
        assertEquals(2L, results.get(0).nombreVehicules());
        assertEquals("Agence A", results.get(0).nom());
        assertEquals(0L, results.get(1).nombreVehicules());
        assertEquals("Agence B", results.get(1).nom());
    }

    private Agence agence(String nom, String adresse) {
        Agence agence = new Agence();
        agence.setNom(nom);
        agence.setAdresse(adresse);
        agence.setVille("Tunis");
        return agence;
    }

    private Vehicule vehicule(String immatriculation, Agence agence) {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(immatriculation);
        vehicule.setMarque("Toyota");
        vehicule.setModele("Yaris");
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setTarifJournalier(BigDecimal.valueOf(100));
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        vehicule.setAgence(agence);
        return vehicule;
    }
}