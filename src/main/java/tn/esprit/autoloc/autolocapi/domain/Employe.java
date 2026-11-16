package tn.esprit.autoloc.autolocapi.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employe")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmploye;

    @Column(nullable = false, length = 50)
    private String nom;

    @Column(nullable = false, length = 50)
    private String prenom;

    @Column(nullable = false, unique = true, length = 20)
    private String cin;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(length = 20)
    private String telephone;

    @Column(nullable = false, length = 50)
    private String poste;

    @Column(nullable = false)
    private LocalDate dateEmbauche;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal salaire;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "id_agence")
    @JsonIgnore
    private Agence agence;

    // ── Symétrisation (Chap9) ──────────────────────────────────────────────
    public void assignAgence(Agence agence) {
        this.agence = agence;
        agence.getEmployes().add(this);
    }

    public void unassignAgence() {
        if (this.agence != null) {
            this.agence.getEmployes().remove(this);
            this.agence = null;
        }
    }
}
