package fr.atelier.absences.service;

import fr.atelier.absences.entity.Etudiant;
import java.util.List;

public interface EtudiantService {
    List<Etudiant> lister();
    Etudiant trouver(Long id);
    void enregistrer(Long id, Etudiant saisie);
    void supprimer(Long id);
}
