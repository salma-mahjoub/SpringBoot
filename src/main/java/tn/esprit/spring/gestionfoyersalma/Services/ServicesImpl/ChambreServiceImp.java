package tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gestionfoyersalma.Entities.*;
import tn.esprit.spring.gestionfoyersalma.Repository.BlocRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.ChambreRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.ReservationRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.UniversiteRepository;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IChambre;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@Service
@AllArgsConstructor
public class ChambreServiceImp implements IChambre {

    ChambreRepository chambreRepository ;
    BlocRepository blocRepository;
    UniversiteRepository universiteRepository;
    ReservationRepository reservationRepository;



    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public Chambre updateChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public Chambre retrieveChambre(long idChambre) {
        return chambreRepository.findById(idChambre).get();
    }

    @Override
    public List<Chambre> getChambresByTypeCAndBlocFoyerCapaciteFoyer(TypeChambre type, long capacite) {
        return chambreRepository.findByTypeCAndBlocFoyerCapaciteFoyer(type, capacite);
    }
    @Override
    public List<Chambre> affecterChambresABloc(List<Long> idChambres, long idBloc) {
        // Récupérer le bloc
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new RuntimeException("Bloc non trouvé avec ID : " + idBloc));

        // Récupérer les chambres
        List<Chambre> chambres = chambreRepository.findAllById(idChambres);


        // Affecter le bloc à chaque chambre
        for (Chambre chambre : chambres) {
            chambre.setBloc(bloc);
        }

        // Sauvegarder toutes les chambres
        return chambreRepository.saveAll(chambres);
    }

    @Override
    public Bloc affecterChambresABloc2(List<Long> idChambres, long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        List<Chambre> chambres = chambreRepository.findByNumeroChambreIn(idChambres);
        for (Chambre chambre : chambres) {
            chambre.setBloc(bloc);
            chambreRepository.save(chambre);
        }
        return bloc;
    }
    @Override
    public List<Chambre> getChambresParNomUniversite(String nomUniversite) {
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite);
        Foyer foyer = universite.getFoyer();

        List<Bloc> blocs = blocRepository.findByFoyerIdFoyer(foyer.getIdFoyer());

        List<Chambre> chambres = new ArrayList<>();
        for (Bloc bloc : blocs) {
            chambres.addAll(chambreRepository.findByBlocIdBloc(bloc.getIdBloc()));
        }

        return chambres;
    }
    @Override
    public List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC) {
        // Solution Keywords
        return chambreRepository.findByBlocIdBlocAndTypeC(idBloc, typeC);

        // OU Solution JPQL
        // return chambreRepository.findChambresByBlocAndTypeJPQL(idBloc, typeC);
    }
    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(LocalDate anneeUniversitaire, String nomUniversite) {
        // Appel du repository ReservationRepository
        return reservationRepository.findReservationsByAnneeAndUniversite(anneeUniversitaire, nomUniversite);
    }

    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            String nomUniversite, TypeChambre type) {

        LocalDate anneeUniversitaire = LocalDate.now(); // Année universitaire actuelle
        return chambreRepository.findChambresNonReservees(nomUniversite, type, anneeUniversitaire);
    }
    @Override
    @Transactional
    public List<Chambre> getChambresNonReserveesCetteAnnee() {
        int annee = LocalDate.now().getYear();

        List<Chambre> chambres = chambreRepository.findAll();

        return chambres.stream()
                .filter(ch -> ch.getReservations().stream()
                        .noneMatch(r -> r.getAnneeUniversitaire() != null &&
                                r.getAnneeUniversitaire().getYear() == annee))
                .toList();
    }






}
