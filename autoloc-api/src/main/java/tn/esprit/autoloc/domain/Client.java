package tn.esprit.autoloc.domain;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Client {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idClient;
    private String nom,prenom,email,telephone,numPermis;
    private LocalDate dateInscription;
    @JsonIgnore @OneToMany(mappedBy="client", cascade=CascadeType.PERSIST) private List<Reservation> reservations = new ArrayList<>();

}
