package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeStrategie;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

import java.util.Map;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long>
        implements IVehiculeService {

    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    /**
     * Pattern Strategy + Spring IoC (Chap8 GoF + Chap7 SOLID OCP)
     * Spring injecte automatiquement toutes les stratégies dans la Map
     * grâce aux composants nommés standard, weekend et longueDuree
     */
    private final Map<String, VehiculeStrategie> vehiculeStrategieOffres;

    public VehiculeServiceImpl(IVehiculeRepository repository,
                                IAgenceRepository agenceRepository,
                                IEquipementRepository equipementRepository,
                                Map<String, VehiculeStrategie> vehiculeStrategieOffres) {
        super(repository);
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
        this.vehiculeStrategieOffres = vehiculeStrategieOffres;
    }

    @Override
    public boolean check(Vehicule v, boolean isNew) {
        return Utils.isNotEmpty(v.getImmatriculation())
            && Utils.isNotEmpty(v.getMarque())
            && Utils.isNotEmpty(v.getModele())
            && v.getCategorie() != null
            && v.getStatut() != null
            && v.getTarifJournalier() != null;
    }

    @Override public String getEntityName() { return "Vehicule"; }
    @Override public Long getId(Vehicule v) { return v.getIdVehicule(); }

    @Override
    public void setFields(Vehicule existingEntity, Vehicule entity) {
        existingEntity.setImmatriculation(entity.getImmatriculation());
        existingEntity.setMarque(entity.getMarque());
        existingEntity.setModele(entity.getModele());
        existingEntity.setCategorie(entity.getCategorie());
        existingEntity.setStatut(entity.getStatut());
        existingEntity.setTarifJournalier(entity.getTarifJournalier());
    }

    @Override
    public double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre) {
        String beanName = switch (offre) {
            case STANDARD -> "standard";
            case WEEKEND -> "weekend";
            case LONGUE_DUREE -> "longueDuree";
        };
        return vehiculeStrategieOffres
                .get(beanName)
                .calcul(vehicule.getTarifJournalier(), nbJours);
    }

    @Override
    public Vehicule desaffecte(Long id) {
        var vehicule = findById(id);
        vehicule.setAgence(null);
        return repository.save(vehicule);
    }

    @Override
    public Vehicule affecte(Long id, Long idAgence) {
        var vehicule = findById(id);
        var agence = agenceRepository.findById(idAgence)
                .orElseThrow();
        vehicule.setAgence(agence);
        return repository.save(vehicule);
    }

    @Override
    public Vehicule affecteEquipement(Long idVehicule, Long idEquipement) {
        var vehicule = findById(idVehicule);
        var equipement = equipementRepository.findById(idEquipement)
                .orElseThrow();
        // ManyToMany : ajouter dans la collection côté propriétaire (Vehicule)
        vehicule.getEquipements().add(equipement);
        return repository.save(vehicule);
    }

    @Override
    public Vehicule desaffecteEquipement(Long idVehicule, Long idEquipement) {
        var vehicule = findById(idVehicule);
        var equipement = equipementRepository.findById(idEquipement)
                .orElseThrow();
        vehicule.getEquipements().remove(equipement);
        return repository.save(vehicule);
    }
}
