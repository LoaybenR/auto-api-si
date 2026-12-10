package tn.esprit.autoloc.domain;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Contrat {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long idContrat;
    private LocalDate dateSignature;
    private BigDecimal montantTotal;
    private boolean valide;
    @JsonIgnore @OneToOne(fetch=FetchType.LAZY) private Reservation reservation;
    @JsonIgnore @OneToMany(mappedBy="contrat", cascade=CascadeType.ALL, orphanRemoval=true) private List<Paiement> paiements = new ArrayList<>();

}
