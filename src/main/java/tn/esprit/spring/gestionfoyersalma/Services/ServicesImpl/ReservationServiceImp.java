package tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gestionfoyersalma.Entities.Chambre;
import tn.esprit.spring.gestionfoyersalma.Entities.Etudiant;
import tn.esprit.spring.gestionfoyersalma.Entities.Reservation;
import tn.esprit.spring.gestionfoyersalma.Repository.ChambreRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.EtudiantRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.ReservationRepository;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IReservation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@Service
@AllArgsConstructor
@Slf4j
public class ReservationServiceImp implements IReservation {
    private  ChambreRepository chambreRepository;
    private  EtudiantRepository etudiantRepository;
    ReservationRepository reservationRepository ;

    @Override
    public List<Reservation> retrieveAllReservation() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation updateReservation(Reservation res) {
        return reservationRepository.save(res);
    }

    @Override
    public Reservation retrieveReservation(String idReservation) {
        return reservationRepository.findById(Long.parseLong(idReservation)).get();
    }
    @Transactional
    @Override
    public Reservation ajouterReservation(long idChambre, long cinEtudiant) {
        Chambre chambre = chambreRepository.findById(idChambre).orElse(null);
        Etudiant etudiant = etudiantRepository.findById(idChambre).orElse(null);



        String numeroChambre =chambre.getNumeroChambre()+"-"+
                chambre.getBloc().getNomBloc()+"-"+ LocalDate.now().getYear();
        Reservation res = Reservation.builder().
                idReservation(numeroChambre).
                estValide(true).
                etudiants(new ArrayList<>()).build();
        reservationRepository.save(res);

        res.getEtudiants().add(etudiant);
        etudiantRepository.save(etudiant);

        chambre.getReservations().add(res);
        chambreRepository.save(chambre);
        return null;
    }

    @Override
    public Reservation annulerReservation(long cinEtudiant) {
        Etudiant e = etudiantRepository.findByCin(cinEtudiant);
        Reservation reservation = reservationRepository.findByEtudiants(e);


        // 1. Mettre à jour l'état de la réservation
        reservation.setEstValide(false);

        // 2. Désaffecter l'étudiant
        reservation.getEtudiants().removeIf(etudiant -> etudiant.getCin() == cinEtudiant);

        // 3. Désaffecter la chambre et mettre à jour sa capacité
        if (reservation.getChambre() != null) {
            Chambre chambre = reservation.getChambre();
            reservation.setChambre(null);
        }

        return reservationRepository.save(reservation);
    }
}
