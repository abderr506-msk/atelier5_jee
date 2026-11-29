package fr.atelier.absences.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 80) @Column(nullable = false, length = 80)
    private String nom;

    @NotBlank @Size(max = 80) @Column(nullable = false, length = 80)
    private String prenom;

    @NotBlank @Size(max = 40) @Column(nullable = false, length = 40)
    private String classe;

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }
}
