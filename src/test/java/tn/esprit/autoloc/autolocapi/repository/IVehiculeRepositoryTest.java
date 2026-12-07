package tn.esprit.autoloc.autolocapi.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.service.VehiculeServiceImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:vehicule-test",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect"
})
class IVehiculeRepositoryTest {

    @Autowired
    private IVehiculeRepository vehiculeRepository;
    @Autowired
    private IAgenceRepository agenceRepository;
    @Autowired
    private IEquipementRepository equipementRepository;

    @Test
    void create_shouldPersistVehicleWithoutAgence_whenAgenceHasNoId() {
        VehiculeServiceImpl service = new VehiculeServiceImpl(
                vehiculeRepository, agenceRepository, equipementRepository, Map.of());
        Vehicule vehicule = vehicule("TU-NO-AGENCE", "120.00");
        vehicule.setAgence(new Agence());

        Vehicule saved = service.create(vehicule);

        assertNull(vehiculeRepository.findById(saved.getIdVehicule()).orElseThrow().getAgence());
    }

    @Test
    void findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc_shouldIncludeThresholdAndSortDescending() {
        vehiculeRepository.saveAll(List.of(
                vehicule("TU-BELOW", "99.99"),
                vehicule("TU-EQUAL", "100.00"),
                vehicule("TU-ABOVE", "150.00")));

        List<Vehicule> result = vehiculeRepository
                .findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(
                        new BigDecimal("100.00"));

        assertEquals(List.of("TU-ABOVE", "TU-EQUAL"),
                result.stream().map(Vehicule::getImmatriculation).toList());
    }

    @Test
    void findByImmatriculationExact_shouldFindExactPlateAndReturnEmptyWhenMissing() {
        Vehicule saved = vehiculeRepository.save(vehicule("TU-EXACT", "100.00"));

        assertEquals(saved.getIdVehicule(), vehiculeRepository
                .findByImmatriculationExact("TU-EXACT").orElseThrow().getIdVehicule());
        assertTrue(vehiculeRepository.findByImmatriculationExact("tu-exact").isEmpty());
    }

    @Test
    void findVehiculesByAgenceEffectifGreaterThanEqual_shouldFilterByAgenceEffectif() {
        Agence agenceAvecEffectif = agence("Agence avec effectif", 5);
        Agence agenceSousSeuil = agence("Agence sous seuil", 4);
        agenceRepository.saveAll(List.of(agenceAvecEffectif, agenceSousSeuil));
        Vehicule eligible = vehicule("TU-EFFECTIF-5", "100.00");
        eligible.setAgence(agenceAvecEffectif);
        Vehicule ineligible = vehicule("TU-EFFECTIF-4", "100.00");
        ineligible.setAgence(agenceSousSeuil);
        vehiculeRepository.saveAll(List.of(eligible, ineligible,
                vehicule("TU-SANS-AGENCE", "100.00")));

        List<Vehicule> result = vehiculeRepository
                .findVehiculesByAgenceEffectifGreaterThanEqual(5);

        assertEquals(List.of("TU-EFFECTIF-5"),
                result.stream().map(Vehicule::getImmatriculation).toList());
    }

    @Test
    void findAllMarques_shouldReturnDistinctBrandsInOrder() {
        vehiculeRepository.saveAll(List.of(
                vehicule("TU-MARQUE-1", "100.00", "Toyota"),
                vehicule("TU-MARQUE-2", "110.00", "Honda"),
                vehicule("TU-MARQUE-3", "120.00", "Toyota")));

        assertEquals(List.of("Honda", "Toyota"), vehiculeRepository.findAllMarques());
    }

    @Test
    void findVehiculesWithTarifAboveAverage_shouldUseStrictComparisonAndSortDescending() {
        vehiculeRepository.saveAll(List.of(
                vehicule("TU-AVG-100", "100.00"),
                vehicule("TU-AVG-200", "200.00"),
                vehicule("TU-AVG-300", "300.00"),
                vehicule("TU-AVG-400", "400.00")));

        List<Vehicule> result = vehiculeRepository.findVehiculesWithTarifAboveAverage();

        assertEquals(List.of("TU-AVG-400", "TU-AVG-300"),
                result.stream().map(Vehicule::getImmatriculation).toList());
    }

    private Vehicule vehicule(String immatriculation, String tarifJournalier) {
        return vehicule(immatriculation, tarifJournalier, "Toyota");
    }

    private Vehicule vehicule(String immatriculation, String tarifJournalier, String marque) {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(immatriculation);
        vehicule.setMarque(marque);
        vehicule.setModele("Yaris");
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setTarifJournalier(new BigDecimal(tarifJournalier));
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        return vehicule;
    }

    private Agence agence(String nom, Integer effectif) {
        Agence agence = new Agence();
        agence.setNom(nom);
        agence.setAdresse("Adresse test");
        agence.setVille("Tunis");
        agence.setEffectif(effectif);
        return agence;
    }
}