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
public class EquipementServiceImpl implements IEquipementService {
    private final IEquipementRepository equipementRepository;

    public List<Equipement> findAll() { return equipementRepository.findAll(); }
    public Equipement findById(Long id) {
        return equipementRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipement introuvable"));
    }
    public Equipement create(Equipement data) {
        data.setIdEquipement(null);
        return equipementRepository.save(data);
    }
    public Equipement update(Long id, Equipement data) {
        Equipement existing = findById(id);
        BeanUtils.copyProperties(data, existing, "idEquipement", "vehicules");
        return existing;
    }
    public void delete(Long id) { equipementRepository.delete(findById(id)); }
}
