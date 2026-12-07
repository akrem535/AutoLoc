package tn.esprit.autoloc.autolocapi.web;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.exception.MultipleChoicesException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();

    @Test
    void handleResourceNotFound_shouldReturnNotFound() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/api/agences/nom/Agence%20inconnue");

        ResponseEntity<ErrorResponse> response = exceptionHandler.handleResourceNotFound(
                new ResourceNotFoundException("Agence", "nom", "Agence inconnue"), request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Agence introuvable avec nom Agence inconnue", response.getBody().message());
    }

    @Test
    void handleMultipleChoices_shouldReturnMultipleChoices() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/api/agences/nom/Agence%20Ariana");

        ResponseEntity<ErrorResponse> response = exceptionHandler.handleMultipleChoices(
                new MultipleChoicesException("Agence", "nom", "Agence Ariana"), request);

        assertEquals(HttpStatus.MULTIPLE_CHOICES, response.getStatusCode());
        assertEquals("Multiple Choices", response.getBody().error());
    }
}