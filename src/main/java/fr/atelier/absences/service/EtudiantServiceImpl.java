package fr.atelier.absences.service;

import fr.atelier.absences.entity.Etudiant;
import fr.atelier.absences.repository.EtudiantRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class EtudiantServiceImpl implements EtudiantService {
    private final EtudiantRepository repository;

    @Autowired
    public EtudiantServiceImpl(EtudiantRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Etudiant> lister() {
        return repository.findAllByOrderByNomAscPrenomAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public Etudiant trouver(Long id) {
        Etudiant element = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return element;
    }

    @Override
    public void enregistrer(Long id, Etudiant saisie) {
        Etudiant element = id == null ? new Etudiant() : trouver(id);
        element.setNom(saisie.getNom());
        element.setPrenom(saisie.getPrenom());
        element.setClasse(saisie.getClasse());
        repository.save(element);
    }

    @Override
    public void supprimer(Long id) {
        repository.delete(trouver(id));
    }
}
