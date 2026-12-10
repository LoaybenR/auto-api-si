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
public class MaintenanceServiceImpl implements IMaintenanceService {
    private final IMaintenanceRepository maintenanceRepository;

    public List<Maintenance> findAll() { return maintenanceRepository.findAll(); }
    public Maintenance findById(Long id) {
        return maintenanceRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Maintenance introuvable"));
    }
    public Maintenance create(Maintenance data) {
        data.setIdMaintenance(null);
        return maintenanceRepository.save(data);
    }
    public Maintenance update(Long id, Maintenance data) {
        Maintenance existing = findById(id);
        BeanUtils.copyProperties(data, existing, "idMaintenance", "vehicule");
        return existing;
    }
    public void delete(Long id) { maintenanceRepository.delete(findById(id)); }
}
