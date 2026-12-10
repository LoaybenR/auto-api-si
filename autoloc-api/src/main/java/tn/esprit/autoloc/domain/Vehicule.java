package tn.esprit.autoloc.domain;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Vehicule {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idVehicule;
    @Column(unique=true,nullable=false) private String immatriculation;
    private String marque,modele;
    @Enumerated(EnumType.STRING) private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    @Enumerated(EnumType.STRING) private StatutVehicule statut;
    @JsonIgnore @ManyToOne(fetch=FetchType.LAZY) private Agence agence;
    @JsonProperty(access=JsonProperty.Access.READ_ONLY) @ManyToMany @JoinTable(name="vehicule_equipement", joinColumns=@JoinColumn(name="id_vehicule"), inverseJoinColumns=@JoinColumn(name="id_equipement")) private Set<Equipement> equipements = new HashSet<>();
    @JsonIgnore @OneToMany(mappedBy="vehicule") private List<Reservation> reservations = new ArrayList<>();
    @JsonIgnore @OneToMany(mappedBy="vehicule") private List<Maintenance> maintenances = new ArrayList<>();

    @JsonProperty(access=JsonProperty.Access.READ_ONLY)
    public Long getIdAgence() { return agence == null ? null : agence.getIdAgence(); }
}
