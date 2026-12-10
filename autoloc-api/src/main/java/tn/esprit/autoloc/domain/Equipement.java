package tn.esprit.autoloc.domain;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Equipement {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idEquipement;
    private String libelle;
    @JsonIgnore @ManyToMany(mappedBy="equipements") private Set<Vehicule> vehicules = new HashSet<>();

}
