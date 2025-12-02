package tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gestionfoyersalma.Entities.Foyer;
import tn.esprit.spring.gestionfoyersalma.Entities.Universite;
import tn.esprit.spring.gestionfoyersalma.Repository.BlocRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.FoyerRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.ReservationRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.UniversiteRepository;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IUniversite;

import java.util.List;
@Service
@AllArgsConstructor
public class UniversiteServiceImp implements IUniversite {
    UniversiteRepository universiteRepository ;
    private final FoyerRepository foyerRepository;


    @Override
    public List<Universite> retrieveAllUniversities() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite addUniversite(Universite u) {
        return universiteRepository.save(u);
    }

    @Override
    public Universite updateUniversite(Universite u) {
        return universiteRepository.save(u);
    }

    @Override
    public Universite retrieveUniversite(long idUniversite) {
        return universiteRepository.findById(idUniversite).get();
    }
    @Override
    public Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite) {
        // Récupérer le foyer
        Foyer foyer = foyerRepository.findById(idFoyer).orElse(null);

        // Récupérer l’université
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite);

        // Lier les deux objets
        universite.setFoyer(foyer);

        // Sauvegarder l’université
        return universiteRepository.save(universite);
    }
    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {
        // Récupérer l'université
        Universite universite = universiteRepository.findById(idUniversite)
                .orElse(null);

        Foyer foyer = universite.getFoyer();
        universite.setFoyer(null);

        foyer.setUniversite(null);
        foyerRepository.save(foyer);

        // Sauvegarder l'université
        Universite updated = universiteRepository.save(universite);

        return updated;
    }

}
