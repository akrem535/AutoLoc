package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;

@Service
public class ReservationServiceImpl extends GenericServiceImpl<Reservation, Long>
        implements IReservationService {

    public ReservationServiceImpl(IReservationRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Reservation r, boolean isNew) {
        return r.getDateDebut() != null
            && r.getDateFin() != null
            && r.getMontantTotal() != null
            && r.getStatut() != null;
    }

    @Override public String getEntityName() { return "Reservation"; }
    @Override public Long getId(Reservation r) { return r.getIdReservation(); }

    @Override
    public void setFields(Reservation existingEntity, Reservation entity) {
        existingEntity.setDateDebut(entity.getDateDebut());
        existingEntity.setDateFin(entity.getDateFin());
        existingEntity.setMontantTotal(entity.getMontantTotal());
        existingEntity.setStatut(entity.getStatut());
    }
}
