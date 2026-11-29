package fr.atelier.absences.service;

import fr.atelier.absences.entity.Absence;
import java.util.List;

public interface AbsenceService {
    List<Absence> lister();
    Absence trouver(Long id);
    void enregistrer(Long id, Absence saisie);
    void supprimer(Long id);
}
