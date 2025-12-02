package tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface;

import tn.esprit.spring.gestionfoyersalma.Entities.Universite;

import java.util.List;

public interface IUniversite {
    List<Universite> retrieveAllUniversities();
    Universite addUniversite (Universite u);
    Universite updateUniversite (Universite u);
    Universite retrieveUniversite (long idUniversite);
    Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite);
    Universite desaffecterFoyerAUniversite(long idUniversite);

}
