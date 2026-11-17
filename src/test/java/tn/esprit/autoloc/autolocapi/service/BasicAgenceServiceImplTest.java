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
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;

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
        assertThrows(IllegalArgumentException.class,
                () -> basicAgenceService.create(new Agence()));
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

        assertThrows(ResourceNotFoundException.class,
                () -> basicAgenceService.update(1L, validAgence()));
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
        assertThrows(UnsupportedOperationException.class,
                () -> basicAgenceService.simuler(validAgence(), 3, VehiculeOffre.STANDARD));
    }

    @Test
    void ajouterEmployes_shouldThrowUnsupportedOperation() {
        assertThrows(UnsupportedOperationException.class,
                () -> basicAgenceService.ajouterEmployes(1L, List.of(new Employe())));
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
