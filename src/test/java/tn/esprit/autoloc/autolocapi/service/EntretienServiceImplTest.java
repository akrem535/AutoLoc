package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.domain.Entretien;
import tn.esprit.autoloc.autolocapi.domain.TypeEntretien;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IEntretienRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntretienServiceImplTest {

    @Mock
    private IEntretienRepository entretienRepository;

    private EntretienServiceImpl entretienService;

    @BeforeEach
    void setUp() {
        entretienService = new EntretienServiceImpl(entretienRepository);
    }

    private Entretien validEntretien() {
        Entretien e = new Entretien();
        e.setType(TypeEntretien.VIDANGE);
        e.setDateEntretien(LocalDate.of(2024, 1, 1));
        e.setCout(new BigDecimal("200"));
        e.setPrestataire("GarageX");
        return e;
    }

    @Test
    void create_shouldSave_whenEntretienIsValid() {
        Entretien e = validEntretien();
        when(entretienRepository.save(e)).thenReturn(e);

        assertSame(e, entretienService.create(e));
        verify(entretienRepository).save(e);
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Entretien e = validEntretien();
        e.setIdEntretien(1L);

        assertThrows(IllegalArgumentException.class, () -> entretienService.create(e));
        verify(entretienRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenEntretienIsInvalid() {
        Entretien invalidEntretien = new Entretien();

        assertThrows(IllegalArgumentException.class,
                () -> entretienService.create(invalidEntretien));
        verify(entretienRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnEntretien_whenExists() {
        Entretien e = validEntretien();
        e.setIdEntretien(1L);
        when(entretienRepository.findById(1L)).thenReturn(Optional.of(e));

        assertSame(e, entretienService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(entretienRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> entretienService.findById(99L));
    }

    @Test
    void findAll_shouldReturnAllEntretiens() {
        when(entretienRepository.findAll()).thenReturn(List.of(validEntretien(), validEntretien()));

        assertEquals(2, entretienService.findAll().size());
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Entretien existing = validEntretien();
        existing.setIdEntretien(1L);
        Entretien input = validEntretien();
        input.setCout(new BigDecimal("350"));
        when(entretienRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(entretienRepository.save(existing)).thenReturn(existing);

        Entretien result = entretienService.update(1L, input);

        assertSame(existing, result);
        assertEquals(new BigDecimal("350"), existing.getCout());
        verify(entretienRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(entretienRepository.findById(1L)).thenReturn(Optional.empty());
        Entretien entretien = validEntretien();

        assertThrows(ResourceNotFoundException.class,
                () -> entretienService.update(1L, entretien));
    }

    @Test
    void update_shouldThrow_whenInvalid() {
        Entretien existing = validEntretien();
        existing.setIdEntretien(1L);
        when(entretienRepository.findById(1L)).thenReturn(Optional.of(existing));
        Entretien invalidEntretien = new Entretien();

        assertThrows(IllegalArgumentException.class,
                () -> entretienService.update(1L, invalidEntretien));
        verify(entretienRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(entretienRepository.existsById(1L)).thenReturn(true);

        entretienService.deleteById(1L);

        verify(entretienRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(entretienRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> entretienService.deleteById(1L));
        verify(entretienRepository, never()).deleteById(any());
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(entretienService.check(validEntretien(), true));
    }

    @Test
    void check_shouldReturnFalse_whenPrestataireMissing() {
        Entretien e = validEntretien();
        e.setPrestataire("");
        assertFalse(entretienService.check(e, true));
    }
}
