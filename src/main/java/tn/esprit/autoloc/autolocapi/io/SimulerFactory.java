package tn.esprit.autoloc.autolocapi.io;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Pattern Factory (Chap8 GoF) :
 * Centralise la création des simulateurs en la confiant à cette Factory.
 * Le code client dépend de ISimuler (abstraction) plutôt que des implémentations concrètes.
 * Spring injecte automatiquement tous les beans ISimuler dans la Map.
 */
@Component
@RequiredArgsConstructor
public class SimulerFactory {

    // Spring injecte automatiquement tous les beans ISimuler (OCP + Factory)
    private final Map<String, ISimuler> simulateurs;

    /**
     * Retourne le simulateur selon le type demandé.
     * ex: "console" -> ConsoleSimulerDecorator
     *     "agenceServiceImpl" -> AgenceServiceImpl (par défaut)
     */
    public ISimuler getSimulateur(String type) {
        ISimuler simulateur = simulateurs.get(type);
        if (simulateur == null) {
            throw new IllegalArgumentException("Type de simulateur inconnu : " + type);
        }
        return simulateur;
    }
}
