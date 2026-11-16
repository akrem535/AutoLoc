package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {

    double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre);

    Vehicule desaffecte(Long id);

    Vehicule affecte(Long id, Long idAgence);

    Vehicule affecteEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecteEquipement(Long idVehicule, Long idEquipement);
}
