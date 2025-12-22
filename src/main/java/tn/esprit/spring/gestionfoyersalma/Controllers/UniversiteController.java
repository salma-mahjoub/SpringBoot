package tn.esprit.spring.gestionfoyersalma.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gestionfoyersalma.Entities.Universite;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IUniversite;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/univeriste")
public class UniversiteController {
    IUniversite universiteService;

    @GetMapping("/all")
    public List<Universite> getAllUniversites() {
        return universiteService.retrieveAllUniversities();
    }

    @PostMapping("/add")
    public Universite addUniversite(@RequestBody Universite u) {
        return universiteService.addUniversite(u);
    }

    @PutMapping("/update")
    public Universite updateUniversite(@RequestBody Universite u) {
        return universiteService.updateUniversite(u);
    }

    @GetMapping("/{id}")
    public Universite getUniversite(@PathVariable("id") Long idUniversite) {
        return universiteService.retrieveUniversite(idUniversite);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUniversite(@PathVariable("id") Long idUniversite) {
        //universiteService.removeUniversite(idUniversite);
    }

    @PutMapping("/affecterFoyerAUniversite/{idFoyer}/{nomUniversite}")
    public Universite affecterFoyerAUniversite(
            @PathVariable ("idFoyer") long idFoyer,
            @PathVariable ("nomUniversite")  String nomUniversite) {

            return universiteService.affecterFoyerAUniversite(idFoyer, nomUniversite);

    }
    @PutMapping("/desaffecterFoyerAUniversite/{idUniversite}")
    public Universite desaffecterFoyerAUniversite(@PathVariable ("idUniversite") long idUniversite) {
        return universiteService.desaffecterFoyerAUniversite(idUniversite);

    }


}

