package tn.esprit.spring.gestionfoyersalma.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;
import tn.esprit.spring.gestionfoyersalma.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    @Query("SELECT r FROM Reservation r " +
            "JOIN r.chambres c " +
            "JOIN c.bloc b " +
            "JOIN b.foyer f " +
            "JOIN f.universite u " +
            "WHERE u.nomUniversite = :nomUniversite " +
            "AND r.anneeUniversitaire = :anneeUniversitaire")
    List<Reservation> findReservationsByAnneeAndUniversite(
            @Param("anneeUniversite") LocalDate anneeUniversite,
            @Param("nomUniversite") String nomUniversite);

}
