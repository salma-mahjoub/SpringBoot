package tn.esprit.spring.gestionfoyersalma.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gestionfoyersalma.Entities.Etudiant;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IEtudiant;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/etudiant")
public class EtudiantController {
    IEtudiant etudiantService;
    @GetMapping("/all")    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }
    @PostMapping("/add")
    public List<Etudiant> addEtudiants(List<Etudiant> etudiants) {
        return etudiantService.addEtudiants(etudiants);
    }
    @PutMapping("/update")

    public Etudiant updateEtudiant(Etudiant e) {
        return etudiantService.updateEtudiant(e);
    }
    @GetMapping("/{id}")

    public Etudiant retrieveEtudiant(long idEtudiant) {
        return etudiantService.retrieveEtudiant(idEtudiant);
    }
    @DeleteMapping("/delete/{id}")

    public void removeEtudiant(long idEtudiant) {
        etudiantService.removeEtudiant(idEtudiant);
    }
}
