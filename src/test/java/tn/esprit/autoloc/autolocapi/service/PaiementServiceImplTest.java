package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.domain.Paiement;
import tn.esprit.autoloc.autolocapi.domain.StatutPaiement;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IPaiementRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaiementServiceImplTest {

    @Mock
    private IPaiementRepository paiementRepository;

    private PaiementServiceImpl paiementService;

    @BeforeEach
    void setUp() {
        paiementService = new PaiementServiceImpl(paiementRepository);
    }

    private Paiement validPaiement() {
        Paiement p = new Paiement();
        p.setMontant(new BigDecimal("500"));
        p.setDatePaiement(LocalDateTime.of(2024, 1, 5, 10, 0));
        p.setModePaiement("CARTE");
        p.setStatut(StatutPaiement.PAYE);
        p.setReferenceTransaction("TX-001");
        return p;
    }

    @Test
    void findById_shouldReturnPaiement_whenExists() {
        Paiement p = validPaiement();
        p.setIdPaiement(1L);
        when(paiementRepository.findById(1L)).thenReturn(Optional.of(p));

        assertSame(p, paiementService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(paiementRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> paiementService.findById(99L));
    }

    @Test
    void findAll_shouldReturnAllPaiements() {
        when(paiementRepository.findAll()).thenReturn(List.of(validPaiement(), validPaiement()));

        assertEquals(2, paiementService.findAll().size());
    }
}
