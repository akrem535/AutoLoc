package tn.esprit.autoloc.autolocapi.calcul;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Offre LONGUE_DUREE :
 * - tarif journalier réduit de 25%
 * - réduction supplémentaire de 5% si le total dépasse 2000
 * @Component("LONGUE_DUREE") — clé de la Map injectée dans VehiculeServiceImpl
 */
@Component("LONGUE_DUREE")
public class LongueDureeTarifStrategy implements VehiculeStrategie {

    @Override
    public double calcul(BigDecimal tarifJournalier, int nbJours) {
        double total = tarifJournalier.doubleValue() * 0.75 * nbJours;
        if (total > 2000) {
            total *= 0.95;
        }
        return total;
    }
}
