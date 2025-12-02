package tn.esprit.spring.gestionfoyersalma.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.gestionfoyersalma.Entities.Etudiant;
import tn.esprit.spring.gestionfoyersalma.Entities.Foyer;

import java.util.List;

public interface EtudiantRepository extends JpaRepository<Etudiant,Long> {
    Etudiant findByCin(long cin);
}
