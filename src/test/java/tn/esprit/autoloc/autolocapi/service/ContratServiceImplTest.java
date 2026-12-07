package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.domain.StatutContrat;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContratServiceImplTest {

    @Mock
    private IContratRepository contratRepository;

    private ContratServiceImpl contratService;

    @BeforeEach
    void setUp() {
        contratService = new ContratServiceImpl(contratRepository);
    }

    private Contrat validContrat() {
        Contrat c = new Contrat();
        c.setNumeroContrat("C-001");
        c.setDateDebut(LocalDate.of(2024, 1, 1));
        c.setDateFin(LocalDate.of(2024, 1, 10));
        c.setMontantTotal(new BigDecimal("1000"));
        c.setStatut(StatutContrat.EN_COURS);
        return c;
    }

    @Test
    void create_shouldSave_whenContratIsValid() {
        Contrat c = validContrat();
        when(contratRepository.save(c)).thenReturn(c);

        assertSame(c, contratService.create(c));
        verify(contratRepository).save(c);
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Contrat c = validContrat();
        c.setIdContrat(1L);

        assertThrows(IllegalArgumentException.class, () -> contratService.create(c));
        verify(contratRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenContratIsInvalid() {
        Contrat invalidContrat = new Contrat();

        assertThrows(IllegalArgumentException.class,
                () -> contratService.create(invalidContrat));
        verify(contratRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnContrat_whenExists() {
        Contrat c = validContrat();
        c.setIdContrat(1L);
        when(contratRepository.findById(1L)).thenReturn(Optional.of(c));

        assertSame(c, contratService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(contratRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> contratService.findById(99L));
    }

    @Test
    void findAll_shouldReturnAllContrats() {
        when(contratRepository.findAll()).thenReturn(List.of(validContrat(), validContrat()));

        assertEquals(2, contratService.findAll().size());
    }

    @Test
    void findContratsSignesCetteAnnee_shouldQueryTheCurrentCalendarYear() {
        List<Contrat> contrats = List.of(validContrat());
        when(contratRepository.findCreatedBetween(any(LocalDateTime.class),
                any(LocalDateTime.class))).thenReturn(contrats);
        LocalDateTime startOfYear = LocalDate.now().withDayOfYear(1).atStartOfDay();

        assertSame(contrats, contratService.findContratsSignesCetteAnnee());

        verify(contratRepository).findCreatedBetween(startOfYear, startOfYear.plusYears(1));
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Contrat existing = validContrat();
        existing.setIdContrat(1L);
        Contrat input = validContrat();
        input.setNumeroContrat("C-002");
        when(contratRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(contratRepository.save(existing)).thenReturn(existing);

        Contrat result = contratService.update(1L, input);

        assertSame(existing, result);
        assertEquals("C-002", existing.getNumeroContrat());
        verify(contratRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(contratRepository.findById(1L)).thenReturn(Optional.empty());
        Contrat contrat = validContrat();

        assertThrows(ResourceNotFoundException.class,
                () -> contratService.update(1L, contrat));
    }

    @Test
    void update_shouldThrow_whenInvalid() {
        Contrat existing = validContrat();
        existing.setIdContrat(1L);
        when(contratRepository.findById(1L)).thenReturn(Optional.of(existing));
        Contrat invalidContrat = new Contrat();

        assertThrows(IllegalArgumentException.class,
                () -> contratService.update(1L, invalidContrat));
        verify(contratRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(contratRepository.existsById(1L)).thenReturn(true);

        contratService.deleteById(1L);

        verify(contratRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(contratRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> contratService.deleteById(1L));
        verify(contratRepository, never()).deleteById(any());
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(contratService.check(validContrat(), true));
    }

    @Test
    void check_shouldReturnFalse_whenStatutMissing() {
        Contrat c = validContrat();
        c.setStatut(null);
        assertFalse(contratService.check(c, true));
    }
}
