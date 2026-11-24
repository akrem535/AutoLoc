package tn.esprit.autoloc.autolocapi.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Entretien;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EntretienMapper {

    @Mapping(source = "vehicule.idVehicule", target = "idVehicule")
    EntretienDTO toDTO(Entretien entretien);

    @Mapping(source = "idVehicule", target = "vehicule.idVehicule")
    Entretien fromDTO(EntretienDTO entretienDTO);

    List<EntretienDTO> toDTOList(List<Entretien> entretiens);

    List<Entretien> fromDTOList(List<EntretienDTO> entretienDTOs);
}
