package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IEmployeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock
    private IEmployeRepository employeRepository;

    private EmployeServiceImpl employeService;

    @BeforeEach
    void setUp() {
        employeService = new EmployeServiceImpl(employeRepository);
    }

    private Employe validEmploye() {
        Employe e = new Employe();
        e.setNom("Test");
        e.setPrenom("User");
        e.setCin("11111111");
        e.setEmail("emp@example.com");
        e.setPoste("Agent");
        e.setDateEmbauche(LocalDate.of(2024, 1, 1));
        e.setSalaire(new BigDecimal("1500"));
        return e;
    }

    @Test
    void create_shouldSave_whenEmployeIsValid() {
        Employe e = validEmploye();
        when(employeRepository.save(e)).thenReturn(e);

        assertSame(e, employeService.create(e));
        verify(employeRepository).save(e);
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Employe e = validEmploye();
        e.setIdEmploye(1L);

        assertThrows(IllegalArgumentException.class, () -> employeService.create(e));
        verify(employeRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenEmployeIsInvalid() {
        Employe invalidEmploye = new Employe();

        assertThrows(IllegalArgumentException.class,
                () -> employeService.create(invalidEmploye));
        verify(employeRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnEmploye_whenExists() {
        Employe e = validEmploye();
        e.setIdEmploye(1L);
        when(employeRepository.findById(1L)).thenReturn(Optional.of(e));

        assertSame(e, employeService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(employeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> employeService.findById(99L));
    }

    @Test
    void findAll_shouldReturnAllEmployes() {
        when(employeRepository.findAll()).thenReturn(List.of(validEmploye(), validEmploye()));

        assertEquals(2, employeService.findAll().size());
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Employe existing = validEmploye();
        existing.setIdEmploye(1L);
        Employe input = validEmploye();
        input.setPoste("Manager");
        when(employeRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(employeRepository.save(existing)).thenReturn(existing);

        Employe result = employeService.update(1L, input);

        assertSame(existing, result);
        assertEquals("Manager", existing.getPoste());
        verify(employeRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(employeRepository.findById(1L)).thenReturn(Optional.empty());
        Employe employe = validEmploye();

        assertThrows(ResourceNotFoundException.class,
                () -> employeService.update(1L, employe));
    }

    @Test
    void update_shouldThrow_whenInvalid() {
        Employe existing = validEmploye();
        existing.setIdEmploye(1L);
        when(employeRepository.findById(1L)).thenReturn(Optional.of(existing));
        Employe invalidEmploye = new Employe();

        assertThrows(IllegalArgumentException.class,
                () -> employeService.update(1L, invalidEmploye));
        verify(employeRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(employeRepository.existsById(1L)).thenReturn(true);

        employeService.deleteById(1L);

        verify(employeRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(employeRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> employeService.deleteById(1L));
        verify(employeRepository, never()).deleteById(any());
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(employeService.check(validEmploye(), true));
    }

    @Test
    void check_shouldReturnFalse_whenSalaireMissing() {
        Employe e = validEmploye();
        e.setSalaire(null);
        assertFalse(employeService.check(e, true));
    }
}
