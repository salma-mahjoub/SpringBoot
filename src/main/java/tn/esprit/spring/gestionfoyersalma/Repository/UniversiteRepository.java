package tn.esprit.spring.gestionfoyersalma.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;
import tn.esprit.spring.gestionfoyersalma.Entities.Universite;

public interface UniversiteRepository extends JpaRepository<Universite,Long> {
    Universite findByNomUniversite(String nomUniversite);


    }
