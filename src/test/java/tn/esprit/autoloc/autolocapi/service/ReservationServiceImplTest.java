package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceImplTest {

    @Mock
    private IReservationRepository reservationRepository;

    private ReservationServiceImpl reservationService;

    @BeforeEach
    void setUp() {
        reservationService = new ReservationServiceImpl(reservationRepository);
    }

    private Reservation validReservation() {
        Reservation r = new Reservation();
        r.setDateDebut(LocalDate.of(2024, 1, 1));
        r.setDateFin(LocalDate.of(2024, 1, 5));
        r.setMontantTotal(new BigDecimal("500"));
        r.setStatut(StatutReservation.EN_ATTENTE);
        return r;
    }

    @Test
    void create_shouldSave_whenReservationIsValid() {
        Reservation r = validReservation();
        when(reservationRepository.save(r)).thenReturn(r);

        assertSame(r, reservationService.create(r));
        verify(reservationRepository).save(r);
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Reservation r = validReservation();
        r.setIdReservation(1L);

        assertThrows(IllegalArgumentException.class, () -> reservationService.create(r));
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenReservationIsInvalid() {
        Reservation invalidReservation = new Reservation();

        assertThrows(IllegalArgumentException.class,
                () -> reservationService.create(invalidReservation));
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnReservation_whenExists() {
        Reservation r = validReservation();
        r.setIdReservation(1L);
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(r));

        assertSame(r, reservationService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(reservationRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> reservationService.findById(99L));
    }

    @Test
    void findAll_shouldReturnAllReservations() {
        when(reservationRepository.findAll()).thenReturn(List.of(validReservation(), validReservation()));

        assertEquals(2, reservationService.findAll().size());
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Reservation existing = validReservation();
        existing.setIdReservation(1L);
        Reservation input = validReservation();
        input.setStatut(StatutReservation.CONFIRMEE);
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(reservationRepository.save(existing)).thenReturn(existing);

        Reservation result = reservationService.update(1L, input);

        assertSame(existing, result);
        assertEquals(StatutReservation.CONFIRMEE, existing.getStatut());
        verify(reservationRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(reservationRepository.findById(1L)).thenReturn(Optional.empty());
        Reservation reservation = validReservation();

        assertThrows(ResourceNotFoundException.class,
                () -> reservationService.update(1L, reservation));
    }

    @Test
    void update_shouldThrow_whenInvalid() {
        Reservation existing = validReservation();
        existing.setIdReservation(1L);
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(existing));
        Reservation invalidReservation = new Reservation();

        assertThrows(IllegalArgumentException.class,
                () -> reservationService.update(1L, invalidReservation));
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(reservationRepository.existsById(1L)).thenReturn(true);

        reservationService.deleteById(1L);

        verify(reservationRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(reservationRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> reservationService.deleteById(1L));
        verify(reservationRepository, never()).deleteById(any());
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(reservationService.check(validReservation(), true));
    }

    @Test
    void check_shouldReturnFalse_whenMontantTotalMissing() {
        Reservation r = validReservation();
        r.setMontantTotal(null);
        assertFalse(reservationService.check(r, true));
    }
}
