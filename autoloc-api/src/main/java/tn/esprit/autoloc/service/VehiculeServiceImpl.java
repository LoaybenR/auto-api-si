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
public class VehiculeServiceImpl implements IVehiculeService {
    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    public List<Vehicule> findAll() { return vehiculeRepository.findAll(); }
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicule introuvable"));
    }
    public Vehicule create(Vehicule data) {
        data.setIdVehicule(null);
        return vehiculeRepository.save(data);
    }
    public Vehicule update(Long id, Vehicule data) {
        Vehicule existing = findById(id);
        BeanUtils.copyProperties(data, existing, "idVehicule", "agence", "equipements", "reservations", "maintenances");
        return existing;
    }
    public void delete(Long id) { vehiculeRepository.delete(findById(id)); }
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule v = findById(idVehicule);
        v.setAgence(agenceRepository.findById(idAgence).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable")));
        return v;
    }
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = findById(idVehicule);
        v.getEquipements().add(equipement(idEquipement));
        return v;
    }
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = findById(idVehicule);
        v.getEquipements().remove(equipement(idEquipement));
        return v;
    }
    private Equipement equipement(Long id) {
        return equipementRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipement introuvable"));
    }
}
