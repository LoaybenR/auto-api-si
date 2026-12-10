package tn.esprit.autoloc.service;
import java.util.List;
import tn.esprit.autoloc.domain.Employe;
public interface IEmployeService {
    List<Employe> findAll();
    Employe findById(Long id);
    Employe create(Employe data);
    Employe update(Long id, Employe data);
    void delete(Long id);
    Employe affecterEmploye(Long idEmploye, Long idAgence);
    Employe desaffecterEmploye(Long idEmploye);
}
