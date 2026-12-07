package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.exception.MultipleChoicesException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.dto.AgenceVehiculeCountDTO;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasicAgenceServiceImplTest {

    @Mock
    private IAgenceRepository agenceRepository;

    private BasicAgenceServiceImpl basicAgenceService;

    @BeforeEach
    void setUp() {
        basicAgenceService = new BasicAgenceServiceImpl(agenceRepository);
    }

    private Agence validAgence() {
        Agence a = new Agence();
        a.setNom("Agence Ariana");
        a.setVille("Tunis");
        a.setAdresse("1 Rue Hedi");
        return a;
    }

    @Test
    void create_shouldSave_whenAgenceIsValid() {
        Agence a = validAgence();
        when(agenceRepository.save(a)).thenReturn(a);

        assertSame(a, basicAgenceService.create(a));
        verify(agenceRepository).save(a);
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Agence a = validAgence();
        a.setIdAgence(1L);

        assertThrows(IllegalArgumentException.class, () -> basicAgenceService.create(a));
        verify(agenceRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenAgenceIsInvalid() {
        Agence invalidAgence = new Agence();

        assertThrows(IllegalArgumentException.class,
                () -> basicAgenceService.create(invalidAgence));
        verify(agenceRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnAgence_whenExists() {
        Agence a = validAgence();
        a.setIdAgence(1L);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));

        assertSame(a, basicAgenceService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> basicAgenceService.findById(99L));
    }

    @Test
    void findByNom_shouldReturnAgence_whenNameIsUnique() {
        Agence agence = validAgence();
        when(agenceRepository.findByNom("Agence Ariana")).thenReturn(List.of(agence));

        assertSame(agence, basicAgenceService.findByNom("Agence Ariana"));
    }

    @Test
    void findByNom_shouldThrowNotFound_whenNameDoesNotExist() {
        when(agenceRepository.findByNom("Agence inconnue")).thenReturn(List.of());

        assertThrows(ResourceNotFoundException.class,
                () -> basicAgenceService.findByNom("Agence inconnue"));
    }

    @Test
    void findByNom_shouldThrowMultipleChoices_whenNameIsNotUnique() {
        when(agenceRepository.findByNom("Agence Ariana"))
                .thenReturn(List.of(validAgence(), validAgence()));

        assertThrows(MultipleChoicesException.class,
                () -> basicAgenceService.findByNom("Agence Ariana"));
    }

    @Test
    void findByAdresseContaining_shouldReturnMatchingAgences() {
        List<Agence> agences = List.of(validAgence());
        when(agenceRepository.findByAdresseContaining("Hedi")).thenReturn(agences);

        assertSame(agences, basicAgenceService.findByAdresseContaining("Hedi"));
    }

    @Test
    void findAllWithVehicleCount_shouldReturnRepositoryResults() {
        List<AgenceVehiculeCountDTO> results = List.of(
                new AgenceVehiculeCountDTO(1L, "Agence A", "Adresse", "Tunis",
                        null, null, 3, 2L));
        when(agenceRepository.findAllWithVehicleCount()).thenReturn(results);

        assertSame(results, basicAgenceService.findAllWithVehicleCount());
    }

    @Test
    void findAll_shouldReturnAllAgences() {
        when(agenceRepository.findAll()).thenReturn(List.of(validAgence(), validAgence()));

        assertEquals(2, basicAgenceService.findAll().size());
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Agence existing = validAgence();
        existing.setIdAgence(1L);
        Agence input = validAgence();
        input.setEmail("new@example.com");
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(agenceRepository.save(existing)).thenReturn(existing);

        Agence result = basicAgenceService.update(1L, input);

        assertSame(existing, result);
        assertEquals("new@example.com", existing.getEmail());
        verify(agenceRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.empty());
        Agence agence = validAgence();

        assertThrows(ResourceNotFoundException.class,
                () -> basicAgenceService.update(1L, agence));
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(agenceRepository.existsById(1L)).thenReturn(true);

        basicAgenceService.deleteById(1L);

        verify(agenceRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(agenceRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> basicAgenceService.deleteById(1L));
        verify(agenceRepository, never()).deleteById(any());
    }

    @Test
    void hasVehicules_shouldReturnTrue_whenAgenceHasVehicules() {
        Agence a = validAgence();
        a.setIdAgence(1L);
        a.getVehicules().add(new Vehicule());
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));

        assertTrue(basicAgenceService.hasVehicules(1L));
    }

    @Test
    void hasVehicules_shouldReturnFalse_whenAgenceHasNoVehicules() {
        Agence a = validAgence();
        a.setIdAgence(1L);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));

        assertFalse(basicAgenceService.hasVehicules(1L));
    }

    @Test
    void simuler_shouldThrowUnsupportedOperation() {
        Agence agence = validAgence();

        assertThrows(UnsupportedOperationException.class,
                () -> basicAgenceService.simuler(agence, 3, VehiculeOffre.STANDARD));
    }

    @Test
    void ajouterEmployes_shouldThrowUnsupportedOperation() {
        List<Employe> employes = List.of(new Employe());

        assertThrows(UnsupportedOperationException.class,
                () -> basicAgenceService.ajouterEmployes(1L, employes));
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(basicAgenceService.check(validAgence(), true));
    }

    @Test
    void check_shouldReturnFalse_whenAdresseMissing() {
        Agence a = validAgence();
        a.setAdresse("");
        assertFalse(basicAgenceService.check(a, true));
    }
}
