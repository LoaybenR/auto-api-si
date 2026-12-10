package tn.esprit.autoloc.domain;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Employe {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idEmploye;
    private String nom,prenom;
    @Enumerated(EnumType.STRING) private RoleEmploye role;
    @JsonIgnore @ManyToOne(fetch=FetchType.LAZY) private Agence agence;

    @JsonProperty(access=JsonProperty.Access.READ_ONLY)
    public Long getIdAgence() { return agence == null ? null : agence.getIdAgence(); }
}
