package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.domain.Sinistre;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.ISinistreRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SinistreServiceImplTest {

    @Mock
    private ISinistreRepository sinistreRepository;

    private SinistreServiceImpl sinistreService;

    @BeforeEach
    void setUp() {
        sinistreService = new SinistreServiceImpl(sinistreRepository);
    }

    private Sinistre validSinistre() {
        Sinistre s = new Sinistre();
        s.setDateSinistre(LocalDate.of(2024, 1, 1));
        s.setDescription("Accrochage pare-chocs");
        s.setCoutReparation(new BigDecimal("800"));
        s.setPrisEnChargeAssurance(Boolean.TRUE);
        return s;
    }

    @Test
    void create_shouldSave_whenSinistreIsValid() {
        Sinistre s = validSinistre();
        when(sinistreRepository.save(s)).thenReturn(s);

        assertSame(s, sinistreService.create(s));
        verify(sinistreRepository).save(s);
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Sinistre s = validSinistre();
        s.setIdSinistre(1L);

        assertThrows(IllegalArgumentException.class, () -> sinistreService.create(s));
        verify(sinistreRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenSinistreIsInvalid() {
        Sinistre invalidSinistre = new Sinistre();

        assertThrows(IllegalArgumentException.class,
                () -> sinistreService.create(invalidSinistre));
        verify(sinistreRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnSinistre_whenExists() {
        Sinistre s = validSinistre();
        s.setIdSinistre(1L);
        when(sinistreRepository.findById(1L)).thenReturn(Optional.of(s));

        assertSame(s, sinistreService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(sinistreRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> sinistreService.findById(99L));
    }

    @Test
    void findAll_shouldReturnAllSinistres() {
        when(sinistreRepository.findAll()).thenReturn(List.of(validSinistre(), validSinistre()));

        assertEquals(2, sinistreService.findAll().size());
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Sinistre existing = validSinistre();
        existing.setIdSinistre(1L);
        Sinistre input = validSinistre();
        input.setCoutReparation(new BigDecimal("1200"));
        when(sinistreRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(sinistreRepository.save(existing)).thenReturn(existing);

        Sinistre result = sinistreService.update(1L, input);

        assertSame(existing, result);
        assertEquals(new BigDecimal("1200"), existing.getCoutReparation());
        verify(sinistreRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(sinistreRepository.findById(1L)).thenReturn(Optional.empty());
        Sinistre sinistre = validSinistre();

        assertThrows(ResourceNotFoundException.class,
                () -> sinistreService.update(1L, sinistre));
    }

    @Test
    void update_shouldThrow_whenInvalid() {
        Sinistre existing = validSinistre();
        existing.setIdSinistre(1L);
        when(sinistreRepository.findById(1L)).thenReturn(Optional.of(existing));
        Sinistre invalidSinistre = new Sinistre();

        assertThrows(IllegalArgumentException.class,
                () -> sinistreService.update(1L, invalidSinistre));
        verify(sinistreRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(sinistreRepository.existsById(1L)).thenReturn(true);

        sinistreService.deleteById(1L);

        verify(sinistreRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(sinistreRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> sinistreService.deleteById(1L));
        verify(sinistreRepository, never()).deleteById(any());
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(sinistreService.check(validSinistre(), true));
    }

    @Test
    void check_shouldReturnFalse_whenPrisEnChargeAssuranceMissing() {
        Sinistre s = validSinistre();
        s.setPrisEnChargeAssurance(null);
        assertFalse(sinistreService.check(s, true));
    }
}
