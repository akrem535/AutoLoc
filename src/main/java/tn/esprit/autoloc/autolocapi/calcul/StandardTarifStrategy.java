package tn.esprit.autoloc.autolocapi.calcul;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Offre STANDARD : tarif journalier × nbJours (pas de réduction)
 * @Component("standard") — clé de la Map injectée dans VehiculeServiceImpl
 */
@Component("standard")
public class StandardTarifStrategy implements VehiculeStrategie {

    @Override
    public double calcul(BigDecimal tarifJournalier, int nbJours) {
        return tarifJournalier.doubleValue() * nbJours;
    }
}
