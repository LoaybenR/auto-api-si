package tn.esprit.autoloc.service;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.repository.*;
import java.util.List;

@Service @Transactional @RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {
    private final IClientRepository clientRepository;

    public List<Client> findAll() { return clientRepository.findAll(); }
    public Client findById(Long id) {
        return clientRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable"));
    }
    public Client create(Client data) {
        data.setIdClient(null);
        return clientRepository.save(data);
    }
    public Client update(Long id, Client data) {
        Client existing = findById(id);
        BeanUtils.copyProperties(data, existing, "idClient", "reservations");
        return existing;
    }
    public void delete(Long id) { clientRepository.delete(findById(id)); }
}
