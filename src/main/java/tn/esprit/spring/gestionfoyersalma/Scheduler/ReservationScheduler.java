package tn.esprit.spring.gestionfoyersalma.Scheduler;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IChambre;

@Service
@AllArgsConstructor
@Slf4j
public class ReservationScheduler {

    private final IChambre chambreService;

    @Scheduled(fixedRate = 30000) // toutes les 30 secondes
    public void afficherChambresNonReserveesCetteAnnee() {
        log.info("----- Vérification des chambres NON réservées cette année -----");

        var chambres = chambreService.getChambresNonReserveesCetteAnnee();

        chambres.forEach(ch -> log.info(
                "Chambre non réservée: Numéro = {}, Bloc = {}",
                ch.getNumeroChambre(),
                ch.getBloc().getNomBloc()
        ));

        log.info("Total chambres non réservées : " + chambres.size());
    }
}
