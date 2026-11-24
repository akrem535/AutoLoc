package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IReservationService;
import tn.esprit.autoloc.autolocapi.web.dto.ReservationDTO;
import tn.esprit.autoloc.autolocapi.web.dto.ReservationMapper;

import java.util.List;

@Tag(name = "Gestion des Réservations")
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;
    private final ReservationMapper reservationMapper;

    @Operation(description = "Récupérer toutes les réservations de la base de données")
    @GetMapping("/retrieve-all-reservations")
    public List<ReservationDTO> getReservations() {
        return reservationMapper.toDTOList(reservationService.findAll());
    }

    @Operation(description = "Récupérer une réservation par son identifiant")
    @GetMapping("/retrieve-reservation/{reservation-id}")
    public ReservationDTO retrieveReservation(@PathVariable("reservation-id") Long reservationId) {
        return reservationMapper.toDTO(reservationService.findById(reservationId));
    }

    @Operation(description = "Ajouter une nouvelle réservation")
    @PostMapping("/add-reservation")
    public ReservationDTO addReservation(@Valid @RequestBody ReservationDTO reservationDTO) {
        return reservationMapper.toDTO(
                reservationService.create(reservationMapper.fromDTO(reservationDTO)));
    }

    @Operation(description = "Modifier une réservation existante")
    @PutMapping("/modify-reservation")
    public ReservationDTO modifyReservation(@Valid @RequestBody ReservationDTO reservationDTO) {
        return reservationMapper.toDTO(
                reservationService.update(reservationDTO.getIdReservation(),
                        reservationMapper.fromDTO(reservationDTO)));
    }

    @Operation(description = "Supprimer une réservation par son identifiant")
    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") Long reservationId) {
        reservationService.deleteById(reservationId);
    }
}
