package fr.atelier.absences.repository;

import fr.atelier.absences.entity.Absence;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

public interface AbsenceRepository extends JpaRepository<Absence, Long> {
    @Override
    @EntityGraph(attributePaths = "etudiant")
    Optional<Absence> findById(Long id);

    @EntityGraph(attributePaths = "etudiant")
    List<Absence> findAllByOrderByDateDescIdDesc();
}
