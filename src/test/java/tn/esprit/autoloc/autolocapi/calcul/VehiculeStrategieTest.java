package tn.esprit.autoloc.autolocapi.calcul;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests unitaires des strategies de tarification (Pattern Strategy).
 */
class VehiculeStrategieTest {

    private final StandardTarifStrategy standard = new StandardTarifStrategy();
    private final WeekendTarifStrategy weekend = new WeekendTarifStrategy();
    private final LongueDureeTarifStrategy longueDuree = new LongueDureeTarifStrategy();

    @Test
    void standard_shouldReturnTarifTimesDays() {
        assertEquals(300.0, standard.calcul(new BigDecimal("100"), 3), 0.0001);
    }

    @Test
    void weekend_shouldApply20PercentReduction() {
        assertEquals(240.0, weekend.calcul(new BigDecimal("100"), 3), 0.0001);
    }

    @Test
    void longueDuree_shouldApply25PercentReductionUnderThreshold() {
        assertEquals(225.0, longueDuree.calcul(new BigDecimal("100"), 3), 0.0001);
    }

    @Test
    void longueDuree_shouldApplyExtra5PercentOverThreshold() {
        // 1000 * 0.75 * 3 = 2250 (> 2000) -> * 0.95 = 2137.5
        assertEquals(2137.5, longueDuree.calcul(new BigDecimal("1000"), 3), 0.0001);
    }
}
