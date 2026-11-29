package fr.atelier.absences.repository;

import fr.atelier.absences.entity.Etudiant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    List<Etudiant> findAllByOrderByNomAscPrenomAsc();
}
