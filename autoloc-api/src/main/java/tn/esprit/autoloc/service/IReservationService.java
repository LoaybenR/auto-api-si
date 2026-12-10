package tn.esprit.autoloc.service;
import java.util.List;
import tn.esprit.autoloc.domain.Reservation;
public interface IReservationService {
    List<Reservation> findAll();
    Reservation findById(Long id);
    Reservation create(Reservation data);
    Reservation update(Long id, Reservation data);
    void delete(Long id);
}
