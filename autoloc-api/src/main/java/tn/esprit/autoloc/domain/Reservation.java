package tn.esprit.autoloc.domain;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Reservation {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idReservation;
    private LocalDate dateDebut,dateFin;
    @Enumerated(EnumType.STRING) private StatutReservation statut;
    @JsonIgnore @ManyToOne(fetch=FetchType.LAZY) private Client client;
    @JsonIgnore @ManyToOne(fetch=FetchType.LAZY) private Vehicule vehicule;
    @JsonIgnore @OneToOne(mappedBy="reservation") private Contrat contrat;

}
