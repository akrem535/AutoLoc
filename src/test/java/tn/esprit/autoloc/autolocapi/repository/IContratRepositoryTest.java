package tn.esprit.autoloc.autolocapi.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.domain.StatutContrat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:contrat-test",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect"
})
class IContratRepositoryTest {

    @Autowired
    private IContratRepository contratRepository;

    @Test
    void findCreatedBetween_shouldReturnContratsCreatedDuringTheRange() {
        Contrat contrat = new Contrat();
        contrat.setNumeroContrat("CONTRAT-COURANT");
        contrat.setDateDebut(LocalDate.now());
        contrat.setDateFin(LocalDate.now().plusDays(1));
        contrat.setMontantTotal(new BigDecimal("100.00"));
        contrat.setStatut(StatutContrat.EN_COURS);
        Contrat saved = contratRepository.saveAndFlush(contrat);
        LocalDateTime start = LocalDate.now().withDayOfYear(1).atStartOfDay();

        List<Contrat> result = contratRepository.findCreatedBetween(start, start.plusYears(1));

        assertEquals(1, result.size());
        assertEquals(saved.getIdContrat(), result.get(0).getIdContrat());
    }
}