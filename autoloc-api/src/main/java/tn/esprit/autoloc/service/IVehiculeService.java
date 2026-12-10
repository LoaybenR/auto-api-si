package tn.esprit.autoloc.service;
import java.util.List;
import tn.esprit.autoloc.domain.Vehicule;
public interface IVehiculeService {
    List<Vehicule> findAll();
    Vehicule findById(Long id);
    Vehicule create(Vehicule data);
    Vehicule update(Long id, Vehicule data);
    void delete(Long id);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}
