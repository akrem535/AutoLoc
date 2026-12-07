package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.calcul.LongueDureeTarifStrategy;
import tn.esprit.autoloc.autolocapi.calcul.StandardTarifStrategy;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeStrategie;
import tn.esprit.autoloc.autolocapi.calcul.WeekendTarifStrategy;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock
    private IVehiculeRepository vehiculeRepository;
    @Mock
    private IAgenceRepository agenceRepository;
    @Mock
    private IEquipementRepository equipementRepository;

    private VehiculeServiceImpl vehiculeService;

    @BeforeEach
    void setUp() {
        Map<String, VehiculeStrategie> strategies = new HashMap<>();
        strategies.put("standard", new StandardTarifStrategy());
        strategies.put("weekend", new WeekendTarifStrategy());
        strategies.put("longueDuree", new LongueDureeTarifStrategy());
        vehiculeService = new VehiculeServiceImpl(
                vehiculeRepository, agenceRepository, equipementRepository, strategies);
    }

    private Vehicule validVehicule() {
        Vehicule v = new Vehicule();
        v.setImmatriculation("TU-100");
        v.setMarque("Toyota");
        v.setModele("Yaris");
        v.setCategorie(CategorieVehicule.CITADINE);
        v.setTarifJournalier(new BigDecimal("100"));
        v.setStatut(StatutVehicule.DISPONIBLE);
        return v;
    }

    // ── CRUD ────────────────────────────────────────────────────────────────

    @Test
    void create_shouldSave_whenVehiculeIsValid() {
        Vehicule v = validVehicule();
        when(vehiculeRepository.save(v)).thenReturn(v);

        assertSame(v, vehiculeService.create(v));
        verify(vehiculeRepository).save(v);
    }

    @Test
    void create_shouldClearAgenceWithoutId() {
        Vehicule v = validVehicule();
        v.setAgence(new Agence());
        when(vehiculeRepository.save(v)).thenReturn(v);

        vehiculeService.create(v);

        assertNull(v.getAgence());
    }

    @Test
    void create_shouldUsePersistedAgenceWhenIdIsProvided() {
        Vehicule v = validVehicule();
        Agence agence = new Agence();
        agence.setIdAgence(1L);
        v.setAgence(new Agence());
        v.getAgence().setIdAgence(1L);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));
        when(vehiculeRepository.save(v)).thenReturn(v);

        vehiculeService.create(v);

        assertSame(agence, v.getAgence());
    }

    @Test
    void create_shouldThrowWhenAgenceIdDoesNotExist() {
        Vehicule v = validVehicule();
        Agence agence = new Agence();
        agence.setIdAgence(99L);
        v.setAgence(agence);
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.create(v));
        verify(vehiculeRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Vehicule v = validVehicule();
        v.setIdVehicule(1L);

        assertThrows(IllegalArgumentException.class, () -> vehiculeService.create(v));
        verify(vehiculeRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenVehiculeIsInvalid() {
        Vehicule invalidVehicule = new Vehicule();

        assertThrows(IllegalArgumentException.class,
                () -> vehiculeService.create(invalidVehicule));
        verify(vehiculeRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnVehicule_whenExists() {
        Vehicule v = validVehicule();
        v.setIdVehicule(1L);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));

        assertSame(v, vehiculeService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(vehiculeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.findById(99L));
    }

    @Test
    void findAll_shouldReturnAllVehicules() {
        when(vehiculeRepository.findAll()).thenReturn(List.of(validVehicule(), validVehicule()));

        assertEquals(2, vehiculeService.findAll().size());
    }

    @Test
    void findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc_shouldReturnRepositoryResults() {
        BigDecimal tarifMinimum = new BigDecimal("100.00");
        List<Vehicule> vehicules = List.of(validVehicule(), validVehicule());
        when(vehiculeRepository
                .findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarifMinimum))
                .thenReturn(vehicules);

        assertSame(vehicules,
                vehiculeService.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(
                        tarifMinimum));
    }

    @Test
    void findVehiculeByImmatriculation_shouldReturnVehicle_whenFound() {
        Vehicule vehicule = validVehicule();
        when(vehiculeRepository.findByImmatriculationExact("TU-100"))
                .thenReturn(Optional.of(vehicule));

        assertSame(vehicule, vehiculeService.findVehiculeByImmatriculation("TU-100"));
    }

    @Test
    void findVehiculeByImmatriculation_shouldThrow_whenNotFound() {
        when(vehiculeRepository.findByImmatriculationExact("TU-UNKNOWN"))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> vehiculeService.findVehiculeByImmatriculation("TU-UNKNOWN"));
    }

    @Test
    void findVehiculesByAgenceEffectifGreaterThanEqual_shouldDelegateToRepository() {
        List<Vehicule> vehicules = List.of(validVehicule());
        when(vehiculeRepository.findVehiculesByAgenceEffectifGreaterThanEqual(5))
                .thenReturn(vehicules);

        assertSame(vehicules, vehiculeService.findVehiculesByAgenceEffectifGreaterThanEqual(5));
    }

    @Test
    void findAllMarques_shouldDelegateToRepository() {
        List<String> marques = List.of("Honda", "Toyota");
        when(vehiculeRepository.findAllMarques()).thenReturn(marques);

        assertSame(marques, vehiculeService.findAllMarques());
    }

    @Test
    void findVehiculesWithTarifAboveAverage_shouldDelegateToRepository() {
        List<Vehicule> vehicules = List.of(validVehicule());
        when(vehiculeRepository.findVehiculesWithTarifAboveAverage()).thenReturn(vehicules);

        assertSame(vehicules, vehiculeService.findVehiculesWithTarifAboveAverage());
    }

    @Test
    void createDefaultVehicule_shouldCreateVehicleWithCurrentDateInUniquePlate() {
        when(vehiculeRepository.save(any(Vehicule.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Vehicule created = vehiculeService.createDefaultVehicule();

        String datePrefix = "AUTO-" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        assertEquals(datePrefix, created.getImmatriculation());
        assertEquals("Toyota", created.getMarque());
        assertEquals("Yaris", created.getModele());
        assertEquals(CategorieVehicule.CITADINE, created.getCategorie());
        assertEquals(new BigDecimal("100.00"), created.getTarifJournalier());
        assertEquals(StatutVehicule.DISPONIBLE, created.getStatut());
        verify(vehiculeRepository).save(created);
    }

    @Test
    void createDefaultVehicule_shouldAddSuffixWhenDatePlateAlreadyExists() {
        String base = "AUTO-" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        when(vehiculeRepository.existsByImmatriculation(base)).thenReturn(true);
        when(vehiculeRepository.existsByImmatriculation(base + "-1")).thenReturn(false);
        when(vehiculeRepository.save(any(Vehicule.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Vehicule created = vehiculeService.createDefaultVehicule();

        assertEquals(base + "-1", created.getImmatriculation());
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Vehicule existing = validVehicule();
        existing.setIdVehicule(1L);
        Vehicule input = validVehicule();
        input.setMarque("Honda");
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(vehiculeRepository.save(existing)).thenReturn(existing);

        Vehicule result = vehiculeService.update(1L, input);

        assertSame(existing, result);
        assertEquals("Honda", existing.getMarque());
        verify(vehiculeRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.empty());
        Vehicule vehicule = validVehicule();

        assertThrows(ResourceNotFoundException.class,
                () -> vehiculeService.update(1L, vehicule));
    }

    @Test
    void update_shouldThrow_whenInvalid() {
        Vehicule existing = validVehicule();
        existing.setIdVehicule(1L);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(existing));
        Vehicule invalidVehicule = new Vehicule();

        assertThrows(IllegalArgumentException.class,
                () -> vehiculeService.update(1L, invalidVehicule));
        verify(vehiculeRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(vehiculeRepository.existsById(1L)).thenReturn(true);

        vehiculeService.deleteById(1L);

        verify(vehiculeRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(vehiculeRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.deleteById(1L));
        verify(vehiculeRepository, never()).deleteById(any());
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(vehiculeService.check(validVehicule(), true));
    }

    @Test
    void check_shouldReturnFalse_whenTarifMissing() {
        Vehicule v = validVehicule();
        v.setTarifJournalier(null);
        assertFalse(vehiculeService.check(v, true));
    }

    // ── Strategie de tarification ─────────────────────────────────────────────

    @Test
    void calculTarif_standard_shouldReturnTarifTimesDays() {
        assertEquals(300.0, vehiculeService.calculTarif(validVehicule(), 3, VehiculeOffre.STANDARD), 0.0001);
    }

    @Test
    void calculTarif_weekend_shouldApply20PercentReduction() {
        assertEquals(240.0, vehiculeService.calculTarif(validVehicule(), 3, VehiculeOffre.WEEKEND), 0.0001);
    }

    @Test
    void calculTarif_longueDuree_shouldApply25PercentReductionUnderThreshold() {
        assertEquals(225.0, vehiculeService.calculTarif(validVehicule(), 3, VehiculeOffre.LONGUE_DUREE), 0.0001);
    }

    @Test
    void calculTarif_longueDuree_shouldApplyExtra5PercentOverThreshold() {
        Vehicule v = validVehicule();
        v.setTarifJournalier(new BigDecimal("1000"));
        // 1000 * 0.75 * 3 = 2250 (> 2000) -> * 0.95 = 2137.5
        assertEquals(2137.5, vehiculeService.calculTarif(v, 3, VehiculeOffre.LONGUE_DUREE), 0.0001);
    }

    // ── Affectation Agence ─────────────────────────────────────────────────────

    @Test
    void affecte_shouldLinkVehiculeToAgence() {
        Vehicule v = validVehicule();
        v.setIdVehicule(1L);
        Agence agence = new Agence();
        agence.setIdAgence(2L);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(agence));
        when(vehiculeRepository.save(v)).thenReturn(v);

        Vehicule result = vehiculeService.affecte(1L, 2L);

        assertSame(agence, result.getAgence());
        verify(vehiculeRepository).save(v);
    }

    @Test
    void desaffecte_shouldUnlinkVehiculeFromAgence() {
        Vehicule v = validVehicule();
        v.setIdVehicule(1L);
        v.setAgence(new Agence());
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(vehiculeRepository.save(v)).thenReturn(v);

        Vehicule result = vehiculeService.desaffecte(1L);

        assertNull(result.getAgence());
        verify(vehiculeRepository).save(v);
    }

    // ── Affectation Equipement (ManyToMany) ───────────────────────────────────

    @Test
    void affecteEquipement_shouldAddEquipementToVehicule() {
        Vehicule v = validVehicule();
        v.setIdVehicule(1L);
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(3L);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(3L)).thenReturn(Optional.of(equipement));
        when(vehiculeRepository.save(v)).thenReturn(v);

        Vehicule result = vehiculeService.affecteEquipement(1L, 3L);

        assertTrue(result.getEquipements().contains(equipement));
        verify(vehiculeRepository).save(v);
    }

    @Test
    void desaffecteEquipement_shouldRemoveEquipementFromVehicule() {
        Vehicule v = validVehicule();
        v.setIdVehicule(1L);
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(3L);
        v.getEquipements().add(equipement);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(3L)).thenReturn(Optional.of(equipement));
        when(vehiculeRepository.save(v)).thenReturn(v);

        Vehicule result = vehiculeService.desaffecteEquipement(1L, 3L);

        assertFalse(result.getEquipements().contains(equipement));
        verify(vehiculeRepository).save(v);
    }
}
