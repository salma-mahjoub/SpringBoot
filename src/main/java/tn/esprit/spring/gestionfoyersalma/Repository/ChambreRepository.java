package tn.esprit.spring.gestionfoyersalma.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;
import tn.esprit.spring.gestionfoyersalma.Entities.Chambre;
import tn.esprit.spring.gestionfoyersalma.Entities.Reservation;
import tn.esprit.spring.gestionfoyersalma.Entities.TypeChambre;

import java.time.LocalDate;
import java.util.List;

public interface ChambreRepository extends JpaRepository<Chambre,Long> {
    List<Chambre> findByTypeCAndBlocFoyerCapaciteFoyer(TypeChambre typeC, long capaciteFoyer);
    List <Chambre> findByNumeroChambreIn(List<Long> numChambre);
    List<Chambre> findByBlocIdBloc(long idBloc);
    Chambre findByReservationsContains(Reservation reservation);
    /// Diapo 20
    //Méthode 1 : Keywords
    List<Chambre> findByBlocIdBlocAndTypeC(long idBloc, TypeChambre typeC);
    //Méthode 2 : Solution JPQL
    @Query("SELECT c FROM Chambre c WHERE c.bloc.idBloc = :idBloc AND c.typeC = :typeC")
    List<Chambre> findChambresByBlocAndTypeJPQL(@Param("idBloc") long idBloc, @Param("typeC") TypeChambre typeC);

    @Query("SELECT c FROM Chambre c " +
            "JOIN c.bloc b " +
            "JOIN b.foyer f " +
            "JOIN Universite u ON u.foyer = f " +
            "WHERE u.nomUniversite = :nomUniversite " +
            "AND c.typeC = :type " +
            "AND NOT EXISTS (" +
            "   SELECT r FROM c.reservations r " +
            "   WHERE r.anneeUniversitaire = :anneeUniversitaire" +
            ")")
    List<Chambre> findChambresNonReservees(
            @Param("nomUniversite") String nomUniversite,
            @Param("type") TypeChambre type,
            @Param("anneeUniversitaire") LocalDate anneeUniversitaire);


}
