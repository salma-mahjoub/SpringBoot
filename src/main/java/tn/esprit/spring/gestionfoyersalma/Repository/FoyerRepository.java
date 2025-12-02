package tn.esprit.spring.gestionfoyersalma.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;
import tn.esprit.spring.gestionfoyersalma.Entities.Foyer;

public interface FoyerRepository extends JpaRepository<Foyer,Long> {

}
