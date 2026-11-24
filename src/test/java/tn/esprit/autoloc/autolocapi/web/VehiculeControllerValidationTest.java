package tn.esprit.autoloc.autolocapi.web;

import jakarta.validation.ConstraintViolation;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import tn.esprit.autoloc.autolocapi.web.controller.VehiculeController;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDTO;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeMapper;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class VehiculeControllerValidationTest {

    private final LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();

    @BeforeEach
    void setUp() {
        validator.afterPropertiesSet();
    }

    @AfterEach
    void tearDown() {
        validator.close();
    }

    @Test
    void validate_shouldReportMessagesForInvalidVehicleFields() {
        VehiculeDTO dto = new VehiculeDTO(
                null,
                " ",
                " ",
                "Y".repeat(51),
                null,
                BigDecimal.ZERO,
                null,
                0L);

        Set<ConstraintViolation<VehiculeDTO>> violations = validator.validate(dto);

        assertViolation(violations, "immatriculation", "L'immatriculation est obligatoire.");
        assertViolation(violations, "marque", "La marque est obligatoire.");
        assertViolation(violations, "modele", "Le modèle ne doit pas dépasser 50 caractères.");
        assertViolation(violations, "categorie", "La catégorie est obligatoire.");
        assertViolation(violations, "tarifJournalier", "Le tarif journalier doit être supérieur à zéro.");
        assertViolation(violations, "statut", "Le statut est obligatoire.");
        assertViolation(violations, "idAgence", "L'identifiant de l'agence doit être positif.");
    }

    @Test
    void create_shouldRejectInvalidRequestBeforeCallingService() throws Exception {
        IVehiculeService service = mock(IVehiculeService.class);
        VehiculeMapper mapper = mock(VehiculeMapper.class);
        MockMvc mockMvc = mockMvc(service, mapper);

        mockMvc.perform(post("/vehicules")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "immatriculation": "",
                                  "marque": "Toyota",
                                  "modele": "Yaris",
                                  "categorie": "CITADINE",
                                  "tarifJournalier": 100,
                                  "statut": "DISPONIBLE"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.validationErrors.immatriculation[0]")
                        .value("L'immatriculation est obligatoire."));

        verifyNoInteractions(service, mapper);
    }

    @Test
    void update_shouldRejectInvalidRequestAndReturnFieldMessage() throws Exception {
        IVehiculeService service = mock(IVehiculeService.class);
        VehiculeMapper mapper = mock(VehiculeMapper.class);
        MockMvc mockMvc = mockMvc(service, mapper);

        mockMvc.perform(put("/vehicules/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "immatriculation": "",
                                  "marque": "Toyota",
                                  "modele": "Yaris",
                                  "categorie": "CITADINE",
                                  "tarifJournalier": 100,
                                  "statut": "DISPONIBLE"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.validationErrors.immatriculation[0]")
                        .value("L'immatriculation est obligatoire."));

        verifyNoInteractions(service, mapper);
    }

    private MockMvc mockMvc(IVehiculeService service, VehiculeMapper mapper) {
        return org.springframework.test.web.servlet.setup.MockMvcBuilders
                .standaloneSetup(new VehiculeController(service, mapper))
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }

    private void assertViolation(Set<ConstraintViolation<VehiculeDTO>> violations,
                                 String property,
                                 String message) {
        assertTrue(violations.stream().anyMatch(violation ->
                violation.getPropertyPath().toString().equals(property)
                        && violation.getMessage().equals(message)),
                "Expected violation for " + property + " with message: " + message);
    }
}