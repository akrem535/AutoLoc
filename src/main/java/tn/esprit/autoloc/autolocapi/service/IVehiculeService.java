package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {

    double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre);

    List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(
            BigDecimal tarifJournalier);

    Vehicule findVehiculeByImmatriculation(String immatriculation);

    List<Vehicule> findVehiculesByAgenceEffectifGreaterThanEqual(Integer effectif);

    List<String> findAllMarques();

    List<Vehicule> findVehiculesWithTarifAboveAverage();

    Vehicule createDefaultVehicule();

    Vehicule desaffecte(Long id);

    Vehicule affecte(Long id, Long idAgence);

    Vehicule affecteEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecteEquipement(Long idVehicule, Long idEquipement);
}
