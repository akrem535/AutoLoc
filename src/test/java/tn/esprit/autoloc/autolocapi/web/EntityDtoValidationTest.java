package tn.esprit.autoloc.autolocapi.web;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.web.dto.ClientDTO;
import tn.esprit.autoloc.autolocapi.web.dto.ContratDTO;
import tn.esprit.autoloc.autolocapi.web.dto.EmployeDTO;
import tn.esprit.autoloc.autolocapi.web.dto.EntretienDTO;
import tn.esprit.autoloc.autolocapi.web.dto.EquipementDTO;
import tn.esprit.autoloc.autolocapi.web.dto.PaiementDTO;
import tn.esprit.autoloc.autolocapi.web.dto.ReservationDTO;
import tn.esprit.autoloc.autolocapi.web.dto.SinistreDTO;

import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertTrue;

class EntityDtoValidationTest {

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
    void validate_shouldRejectMissingRequiredFieldsAcrossEntityDtos() {
        assertInvalidFields(new AgenceDTO(), "nom", "adresse", "ville");
        assertInvalidFields(new ClientDTO(), "nom", "prenom", "cin", "email",
                "dateNaissance", "numeroPermis", "dateExpirationPermis");
        assertInvalidFields(new ContratDTO(), "numeroContrat", "dateDebut", "dateFin",
                "montantTotal", "statut");
        assertInvalidFields(new EmployeDTO(), "nom", "prenom", "cin", "email", "poste",
                "dateEmbauche", "salaire");
        assertInvalidFields(new EntretienDTO(), "type", "dateEntretien", "cout", "prestataire",
                "idVehicule");
        assertInvalidFields(new EquipementDTO(), "nom");
        assertInvalidFields(new PaiementDTO(), "montant", "datePaiement", "modePaiement",
                "statut", "idContrat");
        assertInvalidFields(new ReservationDTO(), "dateDebut", "dateFin", "montantTotal",
                "statut", "idVehicule", "idClient");
        assertInvalidFields(new SinistreDTO(), "dateSinistre", "description", "coutReparation",
                "prisEnChargeAssurance", "idVehicule");
    }

    private void assertInvalidFields(Object dto, String... expectedFields) {
        Set<String> invalidFields = validator.validate(dto).stream()
                .map(violation -> violation.getPropertyPath().toString())
                .collect(Collectors.toSet());

        for (String expectedField : expectedFields) {
            assertTrue(invalidFields.contains(expectedField),
                    "Expected a validation error for " + dto.getClass().getSimpleName()
                            + "." + expectedField);
        }
    }
}