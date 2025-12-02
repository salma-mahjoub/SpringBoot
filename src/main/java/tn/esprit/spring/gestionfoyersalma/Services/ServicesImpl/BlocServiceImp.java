package tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;
import tn.esprit.spring.gestionfoyersalma.Repository.BlocRepository;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IBloc;

import java.util.List;
@Service
@AllArgsConstructor
public class BlocServiceImp implements IBloc {

    BlocRepository bRepository ;

    @Override
    public List<Bloc> retrieveBlocs() {
        return bRepository.findAll();
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return bRepository.save(bloc);
    }

    @Override
    public Bloc addBloc(Bloc bloc) {
        return bRepository.save(bloc); //saveAll() pour ajouter toute une list de bloc
    }

    @Override
    public Bloc retrieveBloc(long idBloc) {
        return bRepository.findById(idBloc).orElse(null); //pour éviter null pointer eception si il n'existe pas
    }

    @Override
    public void removeBloc(long idBloc) {
        bRepository.deleteById(idBloc);

    }
    @Override
    public List<Bloc> getBlocsByNomUniversite(String nomUniversite) {
        return bRepository.findByFoyerUniversiteNomUniversite(nomUniversite);
    }

}
