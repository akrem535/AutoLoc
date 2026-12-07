package tn.esprit.autoloc.autolocapi.web;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import tn.esprit.autoloc.autolocapi.web.controller.VehiculeController;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDTO;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

class VehiculeControllerTest {

    @Test
    void findByTarifJournalier_shouldReturnVehiclesMatchingThreshold() throws Exception {
        IVehiculeService service = mock(IVehiculeService.class);
        VehiculeMapper mapper = mock(VehiculeMapper.class);
        List<Vehicule> vehicules = List.of(new Vehicule());
        List<VehiculeDTO> vehiculeDTOs = List.of(new VehiculeDTO());
        BigDecimal minimum = new BigDecimal("100.00");
        when(service.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(minimum))
                .thenReturn(vehicules);
        when(mapper.toDTOList(vehicules)).thenReturn(vehiculeDTOs);
        MockMvc mockMvc = standaloneSetup(new VehiculeController(service, mapper)).build();

        mockMvc.perform(post("/vehicules/findByTarifJournalier").param("minimum", "100.00"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").exists());

        verify(service)
                .findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(minimum);
    }

    @Test
    void tarifJournalier_shouldRemainAvailableAsLegacyRoute() throws Exception {
        IVehiculeService service = mock(IVehiculeService.class);
        VehiculeMapper mapper = mock(VehiculeMapper.class);
        List<Vehicule> vehicules = List.of(new Vehicule());
        List<VehiculeDTO> vehiculeDTOs = List.of(new VehiculeDTO());
        BigDecimal minimum = new BigDecimal("100.00");
        when(service.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(minimum))
                .thenReturn(vehicules);
        when(mapper.toDTOList(vehicules)).thenReturn(vehiculeDTOs);
        MockMvc mockMvc = standaloneSetup(new VehiculeController(service, mapper)).build();

        mockMvc.perform(post("/vehicules/tarif-journalier").param("minimum", "100.00"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").exists());
    }
}