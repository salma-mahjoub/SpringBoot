package tn.esprit.spring.gestionfoyersalma.Services.ServicesImpl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.gestionfoyersalma.Entities.Chambre;
import tn.esprit.spring.gestionfoyersalma.Entities.Etudiant;
import tn.esprit.spring.gestionfoyersalma.Repository.BlocRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.ChambreRepository;
import tn.esprit.spring.gestionfoyersalma.Repository.EtudiantRepository;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IChambre;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IEtudiant;

import java.util.List;

@Service
@AllArgsConstructor
public class EtudiantImp implements IEtudiant {
    EtudiantRepository bRepository ;



    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return List.of();
    }

    @Override
    public List<Etudiant> addEtudiants(List<Etudiant> etudiants) {
        return bRepository.saveAll(etudiants);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant e) {
        return bRepository.save(e);
    }

    @Override
    public Etudiant retrieveEtudiant(long idEtudiant) {
        return bRepository.findById(idEtudiant).get();
    }

    @Override
    public void removeEtudiant(long idEtudiant) {
        bRepository.deleteById(idEtudiant);

    }


}
