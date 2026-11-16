package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Paiement;

/**
 * Service Paiement — lecture seule (pas de create/update/delete)
 * N'étend que IReadGenericService
 */
public interface IPaiementService extends IReadGenericService<Paiement, Long> {
}
