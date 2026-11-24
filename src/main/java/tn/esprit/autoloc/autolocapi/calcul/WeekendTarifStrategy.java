package tn.esprit.autoloc.autolocapi.calcul;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Offre WEEKEND : tarif journalier réduit de 20%
 * @Component("weekend") — clé de la Map injectée dans VehiculeServiceImpl
 */
@Component("weekend")
public class WeekendTarifStrategy implements VehiculeStrategie {

    @Override
    public double calcul(BigDecimal tarifJournalier, int nbJours) {
        return tarifJournalier.doubleValue() * 0.8 * nbJours;
    }
}
