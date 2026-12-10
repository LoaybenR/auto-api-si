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
public class PaiementServiceImpl implements IPaiementService {
    private final IPaiementRepository paiementRepository;

    public List<Paiement> findAll() { return paiementRepository.findAll(); }
    public Paiement findById(Long id) {
        return paiementRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Paiement introuvable"));
    }
    public Paiement create(Paiement data) {
        data.setIdPaiement(null);
        return paiementRepository.save(data);
    }
    public Paiement update(Long id, Paiement data) {
        Paiement existing = findById(id);
        BeanUtils.copyProperties(data, existing, "idPaiement", "contrat");
        return existing;
    }
    public void delete(Long id) { paiementRepository.delete(findById(id)); }
}
