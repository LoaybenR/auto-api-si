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
public class EmployeServiceImpl implements IEmployeService {
    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;

    public List<Employe> findAll() { return employeRepository.findAll(); }
    public Employe findById(Long id) {
        return employeRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employe introuvable"));
    }
    public Employe create(Employe data) {
        data.setIdEmploye(null);
        return employeRepository.save(data);
    }
    public Employe update(Long id, Employe data) {
        Employe existing = findById(id);
        BeanUtils.copyProperties(data, existing, "idEmploye", "agence");
        return existing;
    }
    public void delete(Long id) { employeRepository.delete(findById(id)); }
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe e = findById(idEmploye);
        if (e.getAgence() != null)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Desaffecter l'employe d'abord");
        e.setAgence(agenceRepository.findById(idAgence).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable")));
        return e;
    }
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe e = findById(idEmploye);
        e.setAgence(null);
        return e;
    }
}
