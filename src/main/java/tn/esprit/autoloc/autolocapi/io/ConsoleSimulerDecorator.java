package tn.esprit.autoloc.autolocapi.io;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;

/**
 * Pattern Decorator (Chap8 GoF) :
 * Ajoute dynamiquement le comportement d'affichage console
 * sans modifier la classe de base AgenceServiceImpl.
 */
@Slf4j
@Component("console")
public class ConsoleSimulerDecorator implements ISimuler {

    private final ISimuler delegate;

    public ConsoleSimulerDecorator(@Qualifier("agenceServiceImpl") ISimuler delegate) {
        this.delegate = delegate;
    }

    @Override
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        log.info("=== RAPPORT DE SIMULATION ===");
        log.info("Id    : {}", agence.getIdAgence());
        log.info("Nom   : {}", agence.getNom());
        log.info("Tel   : {}", agence.getTelephone());
        log.info("Offre : {}", offre);
        log.info("Jours : {}", nbJours);
        log.info("=============================");

        return delegate.simuler(agence, nbJours, offre);
    }
}
