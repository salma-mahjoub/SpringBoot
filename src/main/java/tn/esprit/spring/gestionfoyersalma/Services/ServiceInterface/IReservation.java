package tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface;

import tn.esprit.spring.gestionfoyersalma.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservation {
    List<Reservation> retrieveAllReservation();
    Reservation updateReservation (Reservation res);
    Reservation retrieveReservation (String idReservation);
    public Reservation ajouterReservation (long idChambre, long cinEtudiant) ;
    Reservation annulerReservation(long cinEtudiant);


    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(LocalDate anneeUniversitaire, String nomUniversite);
}
