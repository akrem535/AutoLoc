package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeStrategie;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long>
        implements IVehiculeService {

    private static final String DEFAULT_MARQUE = "Toyota";
    private static final String DEFAULT_MODELE = "Yaris";
    private static final BigDecimal DEFAULT_TARIF_JOURNALIER = new BigDecimal("100.00");

    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final IVehiculeRepository vehiculeRepository;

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
        this.vehiculeRepository = repository;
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
    public Vehicule create(Vehicule vehicule) {
        vehicule.setAgence(resolveAgence(vehicule.getAgence()));
        return super.create(vehicule);
    }

    @Override
    public List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(
            BigDecimal tarifJournalier) {
        return vehiculeRepository
                .findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarifJournalier);
    }

    @Override
    public Vehicule findVehiculeByImmatriculation(String immatriculation) {
        return vehiculeRepository.findByImmatriculationExact(immatriculation)
                .orElseThrow(() -> new ResourceNotFoundException(
                        getEntityName(), "immatriculation", immatriculation));
    }

    @Override
    public List<Vehicule> findVehiculesByAgenceEffectifGreaterThanEqual(Integer effectif) {
        return vehiculeRepository.findVehiculesByAgenceEffectifGreaterThanEqual(effectif);
    }

    @Override
    public List<String> findAllMarques() {
        return vehiculeRepository.findAllMarques();
    }

    @Override
    public List<Vehicule> findVehiculesWithTarifAboveAverage() {
        return vehiculeRepository.findVehiculesWithTarifAboveAverage();
    }

    @Override
    public Vehicule createDefaultVehicule() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(nextDefaultImmatriculation());
        vehicule.setMarque(DEFAULT_MARQUE);
        vehicule.setModele(DEFAULT_MODELE);
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setTarifJournalier(DEFAULT_TARIF_JOURNALIER);
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        return create(vehicule);
    }

    private String nextDefaultImmatriculation() {
        String base = "AUTO-" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        String immatriculation = base;
        int suffix = 1;
        while (vehiculeRepository.existsByImmatriculation(immatriculation)) {
            immatriculation = base + "-" + suffix++;
            if (immatriculation.length() > 20) {
                throw new IllegalStateException("Impossible de générer une immatriculation unique");
            }
        }
        return immatriculation;
    }

    @Override
    public void setFields(Vehicule existingEntity, Vehicule entity) {
        existingEntity.setImmatriculation(entity.getImmatriculation());
        existingEntity.setMarque(entity.getMarque());
        existingEntity.setModele(entity.getModele());
        existingEntity.setCategorie(entity.getCategorie());
        existingEntity.setStatut(entity.getStatut());
        existingEntity.setTarifJournalier(entity.getTarifJournalier());
        existingEntity.setAgence(resolveAgence(entity.getAgence()));
    }

    private Agence resolveAgence(Agence agence) {
        if (agence == null || agence.getIdAgence() == null) {
            return null;
        }

        Long agenceId = agence.getIdAgence();
        return agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", String.valueOf(agenceId)));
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
