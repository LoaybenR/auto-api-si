package tn.esprit.autoloc.domain;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Maintenance {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idMaintenance;
    private LocalDate dateDebut,dateFin;
    private String description;
    @JsonIgnore @ManyToOne(fetch=FetchType.LAZY, cascade=CascadeType.PERSIST) private Vehicule vehicule;

}
