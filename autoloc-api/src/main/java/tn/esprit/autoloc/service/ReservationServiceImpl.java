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
public class ReservationServiceImpl implements IReservationService {
    private final IReservationRepository reservationRepository;

    public List<Reservation> findAll() { return reservationRepository.findAll(); }
    public Reservation findById(Long id) {
        return reservationRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation introuvable"));
    }
    public Reservation create(Reservation data) {
        data.setIdReservation(null);
        return reservationRepository.save(data);
    }
    public Reservation update(Long id, Reservation data) {
        Reservation existing = findById(id);
        BeanUtils.copyProperties(data, existing, "idReservation", "client", "vehicule", "contrat");
        return existing;
    }
    public void delete(Long id) { reservationRepository.delete(findById(id)); }
}
