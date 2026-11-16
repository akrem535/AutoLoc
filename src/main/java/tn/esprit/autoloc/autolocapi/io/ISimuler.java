package tn.esprit.autoloc.autolocapi.io;

import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;

/**
 * ISP (Chap7 SOLID) : interface spécialisée pour la simulation
 * Séparée de IAgenceService pour ne pas forcer tous les clients
 * à dépendre de cette fonctionnalité
 */
public interface ISimuler {
    String simuler(Agence agence, int nbJours, VehiculeOffre offre);
}
