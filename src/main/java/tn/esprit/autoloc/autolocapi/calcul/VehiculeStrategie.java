package tn.esprit.autoloc.autolocapi.calcul;

import java.math.BigDecimal;

/**
 * Pattern Strategy (Chap8 GoF) + OCP (Chap7 SOLID)
 * Interface commune pour toutes les stratégies de tarification.
 * Chaque offre implémente cette interface et est annotée @Component.
 * Spring injecte automatiquement toutes les stratégies dans une Map.
 */
public interface VehiculeStrategie {
    double calcul(BigDecimal tarifJournalier, int nbJours);
}
