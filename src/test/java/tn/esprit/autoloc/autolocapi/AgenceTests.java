package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.autoloc.autolocapi.domain.*;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.fail;

@SpringBootTest
@Disabled("Anciens tests d'atelier — désactivés")
public class AgenceTests {

    @Autowired
    private AgenceRepositoryMock basicAgenceRepository;

    @Autowired
    private IAgenceRepository fullAgenceRepository;

    @Autowired
    private IAgenceService agenceService;

    private void addAgence(CrudRepository<Agence, Long> repository) {
        int suffix = (int) System.currentTimeMillis();
        Vehicule v1 = new Vehicule();
        v1.setImmatriculation("TU" + suffix);
        v1.setMarque("Isuzu");
        v1.setModele("DMax");
        v1.setCategorie(CategorieVehicule.SUV);
        v1.setTarifJournalier(new BigDecimal("100"));
        v1.setStatut(StatutVehicule.EN_MAINTENANCE);
        Vehicule v2 = new Vehicule();
        v2.setImmatriculation("TU" + (suffix + 1));
        v2.setMarque("Toyota");
        v2.setModele("Yaris");
        v2.setCategorie(CategorieVehicule.CITADINE);
        v2.setTarifJournalier(new BigDecimal("80"));
        v2.setStatut(StatutVehicule.DISPONIBLE);
        Agence agence = new Agence();
        agence.setNom("Agence ariana");
        agence.setAdresse("1 Rue Hedi");
        agence.setVille("Tunis");
        agence.setTelephone("71585874");
        v1.setAgence(agence);
        v2.setAgence(agence);
        agence.getVehicules().add(v1);
        agence.getVehicules().add(v2);
        repository.save(agence);
    }

    @Test
    public void basicAddAgence() { addAgence(basicAgenceRepository); }

    @Test
    public void fullAddAgence() { addAgence(fullAgenceRepository); }

    @Test
    public void basicLoadAgence() { fail("Disabled"); }

    @Test
    public void fullLoadAgence() { fail("Disabled"); }

    @Test
    public void loadSortedAgences() { fail("Disabled"); }

    @Test
    public void loadPagedAgences() { fail("Disabled"); }

    @Test
    public void createAgence() { fail("Disabled"); }
}

@Disabled
interface AgenceRepositoryMock extends CrudRepository<Agence, Long> {
}
