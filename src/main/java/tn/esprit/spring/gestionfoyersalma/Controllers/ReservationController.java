package tn.esprit.spring.gestionfoyersalma.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gestionfoyersalma.Entities.Reservation;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IReservation;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {
    IReservation reservationService;

    @GetMapping("/all")
    public List<Reservation> getAllReservations() {
        return reservationService.retrieveAllReservation();
    }


    @PutMapping("/update")
    public Reservation updateReservation(@RequestBody Reservation r) {
        return reservationService.updateReservation(r);
    }

    @GetMapping("/{id}")
    public Reservation getReservation(@PathVariable("id") String idReservation) {
        return reservationService.retrieveReservation(idReservation);
    }
    @PostMapping("/ajouterReservation/{idChambre}/{cinEtudiant}")
    public Reservation ajouterReservation(@PathVariable long idChambre,
                                          @PathVariable long cinEtudiant) {

        return reservationService.ajouterReservation(idChambre, cinEtudiant);
    }
    @PutMapping("/annuler/{cinEtudiant}")
    public Reservation annulerReservation(@PathVariable long cinEtudiant) {
        return reservationService.annulerReservation(cinEtudiant);
    }
    @GetMapping("/parAnneeEtUniversite")
    public List<Reservation> getReservationParAnneeEtUniversite(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate anneeUniversitaire,
            @RequestParam String nomUniversite) {

        return reservationService.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniversitaire, nomUniversite);
    }


}
