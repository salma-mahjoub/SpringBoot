package tn.esprit.spring.gestionfoyersalma.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gestionfoyersalma.Entities.Foyer;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IFoyer;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/foyer")
public class FoyerController {
    IFoyer foyerService;

    @GetMapping("/all")
    public List<Foyer> getAllFoyers() {
        return foyerService.retrieveAllFoyers();
    }

    @PostMapping("/add")
    public Foyer addFoyer(@RequestBody Foyer f) {
        return foyerService.addFoyer(f);
    }

    @PutMapping("/update")
    public Foyer updateFoyer(@RequestBody Foyer f) {
        return foyerService.updateFoyer(f);
    }

    @GetMapping("/{id}")
    public Foyer getFoyer(@PathVariable("id") Long idFoyer) {
        return foyerService.retrieveFoyer(idFoyer);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteFoyer(@PathVariable("id") Long idFoyer) {
        foyerService.removeFoyer(idFoyer);
    }
    @PostMapping("/addWithUniversity/{idUniversite}")
    public Foyer addFoyerAndAssignToUniversity(@RequestBody Foyer foyer, @PathVariable long idUniversite) {
        return foyerService.ajouterFoyerEtAffecterAUniversite(foyer, idUniversite);
    }
    @PostMapping("/addWithUniversity2/{idUniversite}")
    public Foyer ajouterFoyerEtAffecterAUniversite2(@RequestBody Foyer foyer, @PathVariable long idUniversite) {
        return foyerService.ajouterFoyerEtAffecterAUniversite2(foyer, idUniversite);
    }
}
