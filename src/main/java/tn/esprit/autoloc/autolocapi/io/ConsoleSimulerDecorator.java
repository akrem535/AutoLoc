package tn.esprit.autoloc.autolocapi.io;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;

/**
 * Pattern Decorator (Chap8 GoF) :
 * Ajoute dynamiquement le comportement d'affichage console
 * sans modifier la classe de base AgenceServiceImpl.
 *
 * Annotation @Component("console") — Pattern Factory via Spring
 * pour sélectionner ce décorateur par son nom de bean.
 */
@Component("console")
public class ConsoleSimulerDecorator implements ISimuler {

    private final ISimuler delegate;

    public ConsoleSimulerDecorator(@Qualifier("agenceServiceImpl") ISimuler delegate) {
        this.delegate = delegate;
    }

    @Override
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        // Afficher l'entête sur la console
        System.out.println("=== RAPPORT DE SIMULATION ===");
        System.out.println("Id    : " + agence.getIdAgence());
        System.out.println("Nom   : " + agence.getNom());
        System.out.println("Tel   : " + agence.getTelephone());
        System.out.println("Offre : " + offre);
        System.out.println("Jours : " + nbJours);
        System.out.println("=============================");

        // Déléguer au service de base et retourner le total
        return delegate.simuler(agence, nbJours, offre);
    }
}
