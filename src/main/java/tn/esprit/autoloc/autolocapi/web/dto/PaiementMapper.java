package tn.esprit.autoloc.autolocapi.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Paiement;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {

    @Mapping(source = "contrat.idContrat", target = "idContrat")
    PaiementDTO toDTO(Paiement paiement);

    @Mapping(source = "idContrat", target = "contrat.idContrat")
    Paiement fromDTO(PaiementDTO paiementDTO);

    List<PaiementDTO> toDTOList(List<Paiement> paiements);

    List<Paiement> fromDTOList(List<PaiementDTO> paiementDTOs);
}
