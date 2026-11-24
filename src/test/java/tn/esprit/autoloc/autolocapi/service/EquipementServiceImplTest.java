package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipementServiceImplTest {

    @Mock
    private IEquipementRepository equipementRepository;

    private EquipementServiceImpl equipementService;

    @BeforeEach
    void setUp() {
        equipementService = new EquipementServiceImpl(equipementRepository);
    }

    private Equipement validEquipement() {
        Equipement e = new Equipement();
        e.setNom("GPS");
        e.setLibelle("Systeme de navigation");
        e.setDescription("GPS integre");
        return e;
    }

    @Test
    void create_shouldSave_whenEquipementIsValid() {
        Equipement e = validEquipement();
        when(equipementRepository.save(e)).thenReturn(e);

        assertSame(e, equipementService.create(e));
        verify(equipementRepository).save(e);
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Equipement e = validEquipement();
        e.setIdEquipement(1L);

        assertThrows(IllegalArgumentException.class, () -> equipementService.create(e));
        verify(equipementRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenEquipementIsInvalid() {
        Equipement invalidEquipement = new Equipement();

        assertThrows(IllegalArgumentException.class,
                () -> equipementService.create(invalidEquipement));
        verify(equipementRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnEquipement_whenExists() {
        Equipement e = validEquipement();
        e.setIdEquipement(1L);
        when(equipementRepository.findById(1L)).thenReturn(Optional.of(e));

        assertSame(e, equipementService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(equipementRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> equipementService.findById(99L));
    }

    @Test
    void findAll_shouldReturnAllEquipements() {
        when(equipementRepository.findAll()).thenReturn(List.of(validEquipement(), validEquipement()));

        assertEquals(2, equipementService.findAll().size());
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Equipement existing = validEquipement();
        existing.setIdEquipement(1L);
        Equipement input = validEquipement();
        input.setNom("Siège bébé");
        when(equipementRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(equipementRepository.save(existing)).thenReturn(existing);

        Equipement result = equipementService.update(1L, input);

        assertSame(existing, result);
        assertEquals("Siège bébé", existing.getNom());
        verify(equipementRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(equipementRepository.findById(1L)).thenReturn(Optional.empty());
        Equipement equipement = validEquipement();

        assertThrows(ResourceNotFoundException.class,
                () -> equipementService.update(1L, equipement));
    }

    @Test
    void update_shouldThrow_whenInvalid() {
        Equipement existing = validEquipement();
        existing.setIdEquipement(1L);
        when(equipementRepository.findById(1L)).thenReturn(Optional.of(existing));
        Equipement invalidEquipement = new Equipement();

        assertThrows(IllegalArgumentException.class,
                () -> equipementService.update(1L, invalidEquipement));
        verify(equipementRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(equipementRepository.existsById(1L)).thenReturn(true);

        equipementService.deleteById(1L);

        verify(equipementRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(equipementRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> equipementService.deleteById(1L));
        verify(equipementRepository, never()).deleteById(any());
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(equipementService.check(validEquipement(), true));
    }

    @Test
    void check_shouldReturnFalse_whenNomMissing() {
        Equipement e = validEquipement();
        e.setNom(null);
        assertFalse(equipementService.check(e, true));
    }
}
