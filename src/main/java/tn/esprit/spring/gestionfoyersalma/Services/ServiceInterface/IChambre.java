package tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface;

import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;
import tn.esprit.spring.gestionfoyersalma.Entities.Chambre;
import tn.esprit.spring.gestionfoyersalma.Entities.Reservation;
import tn.esprit.spring.gestionfoyersalma.Entities.TypeChambre;

import java.time.LocalDate;
import java.util.List;

public interface IChambre {
    List<Chambre> retrieveAllChambres();
    Chambre addChambre(Chambre c);
    Chambre updateChambre (Chambre c);
    Chambre retrieveChambre (long idChambre);


    List<Chambre> getChambresByTypeCAndBlocFoyerCapaciteFoyer(TypeChambre type, long c);
    List<Chambre> affecterChambresABloc(List<Long> idChambres, long idBloc);

    //Partie 2
    public Bloc affecterChambresABloc2(List<Long> idChambres, long idBloc) ;

    List<Chambre> getChambresParNomUniversite(String nomUniversite);
    List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC);

    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(LocalDate anneeUniversitaire, String nomUniversite);


    List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            String nomUniversite, TypeChambre type);

    List<Chambre> getChambresNonReserveesCetteAnnee();

}
