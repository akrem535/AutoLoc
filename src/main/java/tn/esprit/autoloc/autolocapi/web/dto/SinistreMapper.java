package tn.esprit.autoloc.autolocapi.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Sinistre;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SinistreMapper {

    @Mapping(source = "vehicule.idVehicule", target = "idVehicule")
    SinistreDTO toDTO(Sinistre sinistre);

    @Mapping(source = "idVehicule", target = "vehicule.idVehicule")
    Sinistre fromDTO(SinistreDTO sinistreDTO);

    List<SinistreDTO> toDTOList(List<Sinistre> sinistres);

    List<Sinistre> fromDTOList(List<SinistreDTO> sinistres);
}
