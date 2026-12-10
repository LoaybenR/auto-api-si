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
public class ContratServiceImpl implements IContratService {
    private final IContratRepository contratRepository;

    public List<Contrat> findAll() { return contratRepository.findAll(); }
    public Contrat findById(Long id) {
        return contratRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrat introuvable"));
    }
    public Contrat create(Contrat data) {
        data.setIdContrat(null);
        return contratRepository.save(data);
    }
    public Contrat update(Long id, Contrat data) {
        Contrat existing = findById(id);
        BeanUtils.copyProperties(data, existing, "idContrat", "reservation", "paiements");
        return existing;
    }
    public void delete(Long id) { contratRepository.delete(findById(id)); }
}
