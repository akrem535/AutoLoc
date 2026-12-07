package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.exception.MultipleChoicesException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.dto.AgenceVehiculeCountDTO;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceMapper;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock
    private IAgenceRepository agenceRepository;
    @Mock
    private IVehiculeService vehiculeService;
    @Mock
    private IEmployeService employeService;
    @Mock
    private AgenceMapper agenceMapper;

    private AgenceServiceImpl agenceService;

    @BeforeEach
    void setUp() {
        agenceService = new AgenceServiceImpl(agenceRepository, vehiculeService, employeService, agenceMapper);
    }

    private Agence validAgence() {
        Agence a = new Agence();
        a.setNom("Agence Ariana");
        a.setVille("Tunis");
        a.setAdresse("1 Rue Hedi");
        a.setTelephone("71585874");
        return a;
    }

    // ── CRUD ────────────────────────────────────────────────────────────────

    @Test
    void create_shouldSave_whenAgenceIsValid() {
        Agence a = validAgence();
        when(agenceRepository.save(a)).thenReturn(a);

        assertSame(a, agenceService.create(a));
        verify(agenceRepository).save(a);
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Agence a = validAgence();
        a.setIdAgence(1L);

        assertThrows(IllegalArgumentException.class, () -> agenceService.create(a));
        verify(agenceRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenAgenceIsInvalid() {
        Agence invalidAgence = new Agence();

        assertThrows(IllegalArgumentException.class,
                () -> agenceService.create(invalidAgence));
        verify(agenceRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnAgence_whenExists() {
        Agence a = validAgence();
        a.setIdAgence(1L);
        AgenceDTO dto = new AgenceDTO();
        dto.setIdAgence(1L);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));
        when(agenceMapper.toDTO(a)).thenReturn(dto);

        assertEquals(dto, agenceService.findByIdDTO(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> agenceService.findByIdDTO(99L));
    }

    @Test
    void findByNom_shouldReturnAgence_whenNameIsUnique() {
        Agence agence = validAgence();
        when(agenceRepository.findByNom("Agence Ariana")).thenReturn(List.of(agence));

        assertSame(agence, agenceService.findByNom("Agence Ariana"));
    }

    @Test
    void findByNom_shouldThrowNotFound_whenNameDoesNotExist() {
        when(agenceRepository.findByNom("Agence inconnue")).thenReturn(List.of());

        assertThrows(ResourceNotFoundException.class,
                () -> agenceService.findByNom("Agence inconnue"));
    }

    @Test
    void findByNom_shouldThrowMultipleChoices_whenNameIsNotUnique() {
        when(agenceRepository.findByNom("Agence Ariana"))
                .thenReturn(List.of(validAgence(), validAgence()));

        assertThrows(MultipleChoicesException.class,
                () -> agenceService.findByNom("Agence Ariana"));
    }

    @Test
    void findByAdresseContaining_shouldReturnMatchingAgences() {
        List<Agence> agences = List.of(validAgence());
        when(agenceRepository.findByAdresseContaining("Hedi")).thenReturn(agences);

        assertSame(agences, agenceService.findByAdresseContaining("Hedi"));
    }

    @Test
    void findAllWithVehicleCount_shouldReturnRepositoryResults() {
        List<AgenceVehiculeCountDTO> results = List.of(
                new AgenceVehiculeCountDTO(1L, "Agence A", "Adresse", "Tunis",
                        null, null, 3, 2L));
        when(agenceRepository.findAllWithVehicleCount()).thenReturn(results);

        assertSame(results, agenceService.findAllWithVehicleCount());
    }

    @Test
    void findAll_shouldReturnAllAgences() {
        List<Agence> agences = List.of(validAgence(), validAgence());
        List<AgenceDTO> dtos = List.of(new AgenceDTO(), new AgenceDTO());
        when(agenceRepository.findAll()).thenReturn(agences);
        when(agenceMapper.toDTOList(agences)).thenReturn(dtos);

        assertEquals(2, agenceService.findAllDTO().size());
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Agence existing = validAgence();
        existing.setIdAgence(1L);
        Agence input = validAgence();
        input.setVille("Sfax");
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(agenceRepository.save(existing)).thenReturn(existing);

        Agence result = agenceService.update(1L, input);

        assertSame(existing, result);
        assertEquals("Sfax", existing.getVille());
        verify(agenceRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.empty());
        Agence agence = validAgence();

        assertThrows(ResourceNotFoundException.class,
                () -> agenceService.update(1L, agence));
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(agenceRepository.existsById(1L)).thenReturn(true);

        agenceService.deleteById(1L);

        verify(agenceRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(agenceRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> agenceService.deleteById(1L));
        verify(agenceRepository, never()).deleteById(any());
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(agenceService.check(validAgence(), true));
    }

    @Test
    void check_shouldReturnFalse_whenVilleMissing() {
        Agence a = validAgence();
        a.setVille(null);
        assertFalse(agenceService.check(a, true));
    }

    // ── hasVehicules ─────────────────────────────────────────────────────────

    @Test
    void hasVehicules_shouldReturnTrue_whenAgenceHasVehicules() {
        Agence a = validAgence();
        a.setIdAgence(1L);
        a.getVehicules().add(new Vehicule());
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));

        assertTrue(agenceService.hasVehicules(1L));
    }

    @Test
    void hasVehicules_shouldReturnFalse_whenAgenceHasNoVehicules() {
        Agence a = validAgence();
        a.setIdAgence(1L);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));

        assertFalse(agenceService.hasVehicules(1L));
    }

    // ── simuler ──────────────────────────────────────────────────────────────

    @Test
    void simuler_shouldSumTarifsOfAllVehicules() {
        Agence a = validAgence();
        Vehicule v1 = new Vehicule();
        Vehicule v2 = new Vehicule();
        a.getVehicules().add(v1);
        a.getVehicules().add(v2);
        when(vehiculeService.calculTarif(v1, 3, VehiculeOffre.STANDARD)).thenReturn(100.0);
        when(vehiculeService.calculTarif(v2, 3, VehiculeOffre.STANDARD)).thenReturn(200.0);

        String rapport = agenceService.simuler(a, 3, VehiculeOffre.STANDARD);

        assertTrue(rapport.contains("Total: 300.0"));
    }

    @Test
    void simuler_shouldReturnZero_whenNoVehicules() {
        Agence a = validAgence();

        String rapport = agenceService.simuler(a, 3, VehiculeOffre.STANDARD);

        assertTrue(rapport.contains("Total: 0.0"));
    }

    @Test
    void simuler_shouldReturnZero_whenVehiculesNull() {
        Agence a = validAgence();
        ReflectionTestUtils.setField(a, "vehicules", null);

        String rapport = agenceService.simuler(a, 3, VehiculeOffre.STANDARD);

        assertTrue(rapport.contains("Total: 0.0"));
    }

    // ── ajouterEmployes ───────────────────────────────────────────────────────

    @Test
    void ajouterEmployes_shouldCreateEmployesAndUpdateEffectif() {
        Agence a = validAgence();
        a.setIdAgence(1L);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));
        when(agenceRepository.save(a)).thenReturn(a);

        Employe e1 = new Employe();
        Employe e2 = new Employe();
        Agence result = agenceService.ajouterEmployes(1L, List.of(e1, e2));

        assertEquals(2, result.getEffectif());
        assertSame(a, e1.getAgence());
        assertSame(a, e2.getAgence());
        verify(employeService, times(2)).create(any(Employe.class));
        verify(agenceRepository).save(a);
    }

    @Test
    void ajouterEmployes_shouldAddToExistingEffectif() {
        Agence a = validAgence();
        a.setIdAgence(1L);
        a.setEffectif(5);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));
        when(agenceRepository.save(a)).thenReturn(a);

        Agence result = agenceService.ajouterEmployes(1L, List.of(new Employe()));

        assertEquals(6, result.getEffectif());
        verify(employeService).create(any(Employe.class));
    }
}
