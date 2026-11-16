package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.repository.IClientRepository;

@Service
public class ClientServiceImpl extends GenericServiceImpl<Client, Long>
        implements IClientService {

    public ClientServiceImpl(IClientRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Client c, boolean isNew) {
        return Utils.isNotEmpty(c.getNom())
            && Utils.isNotEmpty(c.getPrenom())
            && Utils.isNotEmpty(c.getCin())
            && Utils.isNotEmpty(c.getEmail())
            && c.getDateNaissance() != null
            && c.getDateExpirationPermis() != null;
    }

    @Override public String getEntityName() { return "Client"; }
    @Override public Long getId(Client c) { return c.getIdClient(); }

    @Override
    public void setFields(Client existingEntity, Client entity) {
        existingEntity.setNom(entity.getNom());
        existingEntity.setPrenom(entity.getPrenom());
        existingEntity.setCin(entity.getCin());
        existingEntity.setEmail(entity.getEmail());
        existingEntity.setTelephone(entity.getTelephone());
        existingEntity.setAdresse(entity.getAdresse());
        existingEntity.setDateNaissance(entity.getDateNaissance());
        existingEntity.setNumeroPermis(entity.getNumeroPermis());
        existingEntity.setDateExpirationPermis(entity.getDateExpirationPermis());
    }
}
