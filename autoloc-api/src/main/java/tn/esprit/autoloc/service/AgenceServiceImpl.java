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
public class AgenceServiceImpl implements IAgenceService {
    private final IAgenceRepository agenceRepository;

    public List<Agence> findAll() { return agenceRepository.findAll(); }
    public Agence findById(Long id) {
        return agenceRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable"));
    }
    public Agence create(Agence data) {
        data.setIdAgence(null);
        return agenceRepository.save(data);
    }
    public Agence update(Long id, Agence data) {
        Agence existing = findById(id);
        BeanUtils.copyProperties(data, existing, "idAgence", "vehicules", "employes");
        return existing;
    }
    public void delete(Long id) { agenceRepository.delete(findById(id)); }
}
