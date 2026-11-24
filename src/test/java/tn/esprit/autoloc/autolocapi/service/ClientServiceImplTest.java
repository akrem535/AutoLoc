package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IClientRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private IClientRepository clientRepository;

    private ClientServiceImpl clientService;

    @BeforeEach
    void setUp() {
        clientService = new ClientServiceImpl(clientRepository);
    }

    private Client validClient() {
        Client c = new Client();
        c.setNom("Mihoubi");
        c.setPrenom("Akrem");
        c.setCin("12345678");
        c.setEmail("akrem@example.com");
        c.setDateNaissance(LocalDate.of(1995, 1, 1));
        c.setDateExpirationPermis(LocalDate.of(2030, 1, 1));
        return c;
    }

    @Test
    void create_shouldSave_whenClientIsValid() {
        Client c = validClient();
        when(clientRepository.save(c)).thenReturn(c);

        Client result = clientService.create(c);

        assertSame(c, result);
        verify(clientRepository).save(c);
    }

    @Test
    void create_shouldThrow_whenIdIsNotNull() {
        Client c = validClient();
        c.setIdClient(1L);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> clientService.create(c));
        assertTrue(ex.getMessage().contains("identifiant"));
        verify(clientRepository, never()).save(any());
    }

    @Test
    void create_shouldThrow_whenClientIsInvalid() {
        Client c = new Client();

        assertThrows(IllegalArgumentException.class, () -> clientService.create(c));
        verify(clientRepository, never()).save(any());
    }

    @Test
    void findById_shouldReturnClient_whenExists() {
        Client c = validClient();
        c.setIdClient(1L);
        when(clientRepository.findById(1L)).thenReturn(Optional.of(c));

        assertSame(c, clientService.findById(1L));
    }

    @Test
    void findById_shouldThrow_whenNotFound() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> clientService.findById(99L));
    }

    @Test
    void findAll_shouldReturnAllClients() {
        when(clientRepository.findAll()).thenReturn(List.of(validClient(), validClient()));

        assertEquals(2, clientService.findAll().size());
    }

    @Test
    void update_shouldUpdate_whenValid() {
        Client existing = validClient();
        existing.setIdClient(1L);
        Client input = validClient();
        input.setNom("NouveauNom");
        when(clientRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(clientRepository.save(existing)).thenReturn(existing);

        Client result = clientService.update(1L, input);

        assertSame(existing, result);
        assertEquals("NouveauNom", existing.getNom());
        verify(clientRepository).save(existing);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(clientRepository.findById(1L)).thenReturn(Optional.empty());
        Client client = validClient();

        assertThrows(ResourceNotFoundException.class,
                () -> clientService.update(1L, client));
    }

    @Test
    void update_shouldThrow_whenInvalid() {
        Client existing = validClient();
        existing.setIdClient(1L);
        when(clientRepository.findById(1L)).thenReturn(Optional.of(existing));
        Client invalidClient = new Client();

        assertThrows(IllegalArgumentException.class,
                () -> clientService.update(1L, invalidClient));
        verify(clientRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldDelete_whenExists() {
        when(clientRepository.existsById(1L)).thenReturn(true);

        clientService.deleteById(1L);

        verify(clientRepository).deleteById(1L);
    }

    @Test
    void deleteById_shouldThrow_whenNotFound() {
        when(clientRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> clientService.deleteById(1L));
        verify(clientRepository, never()).deleteById(any());
    }

    @Test
    void check_shouldReturnTrue_whenValid() {
        assertTrue(clientService.check(validClient(), true));
    }

    @Test
    void check_shouldReturnFalse_whenNomMissing() {
        Client c = validClient();
        c.setNom("");
        assertFalse(clientService.check(c, true));
    }
}
