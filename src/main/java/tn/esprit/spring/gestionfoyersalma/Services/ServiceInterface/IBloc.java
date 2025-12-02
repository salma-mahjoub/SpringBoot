package tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface;

import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;

import java.util.List;

public interface IBloc {
    List<Bloc> retrieveBlocs();
    Bloc updateBloc (Bloc bloc);
    Bloc addBloc (Bloc bloc);
    Bloc retrieveBloc (long idBloc);
    void removeBloc (long idBloc);

    List<Bloc> getBlocsByNomUniversite(String nomUniversite);
}
