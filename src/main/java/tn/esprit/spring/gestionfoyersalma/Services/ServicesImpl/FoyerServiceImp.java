package tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;
import tn.esprit.spring.gestionfoyersalma.Entities.Foyer;
import tn.esprit.spring.gestionfoyersalma.Entities.Universite;
import tn.esprit.spring.gestionfoyersalma.Repository.BlocRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.FoyerRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.UniversiteRepository;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IFoyer;

import java.util.List;
@Service
@AllArgsConstructor
public class FoyerServiceImp implements IFoyer {
    FoyerRepository foyerRepository ;
    private UniversiteRepository universiteRepository;
    private BlocRepository blocRepository;



    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public Foyer updateFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public Foyer retrieveFoyer(long idFoyer) {
        return foyerRepository.findById(idFoyer).get();
    }

    @Override
    public void removeFoyer(long idFoyer) {
        foyerRepository.deleteById(idFoyer);

    }
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {
        // Récupérer l'université
        Universite universite = universiteRepository.findById(idUniversite)
                .orElseThrow(() -> new RuntimeException("Université introuvable"));

        // Lier chaque bloc au foyer
        if (foyer.getBlocs() != null) {
            for (Bloc bloc : foyer.getBlocs()) {
                bloc.setFoyer(foyer);
            }
        }

        // Sauvegarder le foyer avec les blocs encapsulés
        Foyer savedFoyer = foyerRepository.save(foyer);

        // Affecter le foyer à l'université
        universite.setFoyer(savedFoyer);
        universiteRepository.save(universite);

        return savedFoyer;
    }

    @Override
    public Foyer ajouterFoyerEtAffecterAUniversite2(Foyer foyer, long idUniversite) {
        Universite universite = universiteRepository.findById(idUniversite).orElse(null);
        Foyer savedFoyer = foyerRepository.save(foyer); //Ajouter foyer et bloc
        for (Bloc bloc : savedFoyer.getBlocs()) {
            bloc.setFoyer(savedFoyer);
            blocRepository.save(bloc);
        }
        universite.setFoyer(savedFoyer);
        universiteRepository.save(universite);

        return null;
    }
}
