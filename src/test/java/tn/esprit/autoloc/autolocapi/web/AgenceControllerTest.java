package tn.esprit.autoloc.autolocapi.web;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;
import tn.esprit.autoloc.autolocapi.web.controller.AgenceController;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceMapper;

import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

class AgenceControllerTest {

    @Test
    void findByNom_shouldReturnAgence_whenRequestedWithPost() throws Exception {
        IAgenceService service = mock(IAgenceService.class);
        AgenceMapper mapper = mock(AgenceMapper.class);
        Agence agence = new Agence();
        AgenceDTO agenceDTO = new AgenceDTO();
        agenceDTO.setNom("Agence Ariana");
        when(service.findByNom("Agence Ariana")).thenReturn(agence);
        when(mapper.toDTO(agence)).thenReturn(agenceDTO);
        MockMvc mockMvc = standaloneSetup(new AgenceController(service, mapper)).build();

        mockMvc.perform(post("/agences/findByNom").param("nom", "Agence Ariana"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Agence Ariana"));
    }

    @Test
    void findByAdresse_shouldReturnMatchingAgences() throws Exception {
        IAgenceService service = mock(IAgenceService.class);
        AgenceMapper mapper = mock(AgenceMapper.class);
        List<Agence> agences = List.of(new Agence());
        AgenceDTO agenceDTO = new AgenceDTO();
        agenceDTO.setAdresse("1 Rue Hedi");
        when(service.findByAdresseContaining("Hedi")).thenReturn(agences);
        when(mapper.toDTOList(agences)).thenReturn(List.of(agenceDTO));
        MockMvc mockMvc = standaloneSetup(new AgenceController(service, mapper)).build();

        mockMvc.perform(post("/agences/findByAdresse").param("adresse", "Hedi"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].adresse").value("1 Rue Hedi"));
    }

    @Test
    void searchByAdresse_shouldRemainAvailableAsLegacyRoute() throws Exception {
        IAgenceService service = mock(IAgenceService.class);
        AgenceMapper mapper = mock(AgenceMapper.class);
        List<Agence> agences = List.of(new Agence());
        AgenceDTO agenceDTO = new AgenceDTO();
        agenceDTO.setAdresse("1 Rue Hedi");
        when(service.findByAdresseContaining("Hedi")).thenReturn(agences);
        when(mapper.toDTOList(agences)).thenReturn(List.of(agenceDTO));
        MockMvc mockMvc = standaloneSetup(new AgenceController(service, mapper)).build();

        mockMvc.perform(post("/agences/searchByAdresse").param("adresse", "Hedi"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].adresse").value("1 Rue Hedi"));
    }
}