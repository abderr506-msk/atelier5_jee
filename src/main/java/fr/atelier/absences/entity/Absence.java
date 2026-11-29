package fr.atelier.absences.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class Absence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) @Column(nullable = false)
    private LocalDate date;

    @Size(max = 200) @Column(length = 200)
    private String motif;

    @NotNull @ManyToOne(optional = false, fetch = FetchType.LAZY) @JoinColumn(nullable = false)
    private Etudiant etudiant;

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }
}
