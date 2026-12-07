package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Contrat;

import java.util.List;

public interface IContratService extends IGenericService<Contrat, Long> {

    List<Contrat> findContratsSignesCetteAnnee();
}
