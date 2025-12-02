package tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface;

import tn.esprit.spring.gestionfoyersalma.Entities.Foyer;

import java.util.List;

public interface IFoyer {
    List<Foyer> retrieveAllFoyers();
    Foyer addFoyer (Foyer f);
    Foyer updateFoyer (Foyer f);
    Foyer retrieveFoyer (long idFoyer);
    void removeFoyer (long idFoyer);
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) ;

    public Foyer ajouterFoyerEtAffecterAUniversite2(Foyer foyer, long idUniversite) ;


}
