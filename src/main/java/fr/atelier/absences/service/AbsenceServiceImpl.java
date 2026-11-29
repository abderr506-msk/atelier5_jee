package fr.atelier.absences.service;

import fr.atelier.absences.entity.Absence;
import fr.atelier.absences.repository.AbsenceRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class AbsenceServiceImpl implements AbsenceService {
    private final AbsenceRepository repository;

    @Autowired
    public AbsenceServiceImpl(AbsenceRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Absence> lister() {
        return repository.findAllByOrderByDateDescIdDesc();
    }

    @Override
    @Transactional(readOnly = true)
    public Absence trouver(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @Override
    public void enregistrer(Long id, Absence saisie) {
        Absence element = id == null ? new Absence() : trouver(id);
        element.setDate(saisie.getDate());
        element.setMotif(saisie.getMotif());
        element.setEtudiant(saisie.getEtudiant());
        repository.save(element);
    }

    @Override
    public void supprimer(Long id) {
        repository.delete(trouver(id));
    }
}
