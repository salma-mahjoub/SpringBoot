package tn.esprit.spring.gestionfoyersalma.Repository;
import lombok.AllArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;
import  org.springframework.stereotype.Repository;
import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;

import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc,Long>{

    List<Bloc> findByFoyerUniversiteNomUniversite(String nom);
    List<Bloc> findByFoyerIdFoyer(long idFoyer);


}
