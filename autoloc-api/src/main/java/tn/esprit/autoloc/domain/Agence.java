package tn.esprit.autoloc.domain;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Agence {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idAgence;
    private String nom,ville,adresse,telephone;
    @JsonIgnore @OneToMany(mappedBy="agence") private List<Vehicule> vehicules = new ArrayList<>();
    @JsonIgnore @OneToMany(mappedBy="agence") private List<Employe> employes = new ArrayList<>();

}
