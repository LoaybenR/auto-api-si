package tn.esprit.autoloc.service;
import java.util.List;
import tn.esprit.autoloc.domain.Client;
public interface IClientService {
    List<Client> findAll();
    Client findById(Long id);
    Client create(Client data);
    Client update(Long id, Client data);
    void delete(Long id);
}
