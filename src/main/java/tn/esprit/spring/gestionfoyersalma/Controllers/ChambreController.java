package tn.esprit.spring.gestionfoyersalma.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;
import tn.esprit.spring.gestionfoyersalma.Entities.Chambre;
import tn.esprit.spring.gestionfoyersalma.Entities.TypeChambre;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IChambre;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/chambre")
public class ChambreController {
    IChambre chambreService;

    @GetMapping("/all")
    public List<Chambre> getAllChambres() {
        return chambreService.retrieveAllChambres();
    }

    @PostMapping("/add")
    public Chambre addChambre(@RequestBody Chambre c) {
        return chambreService.addChambre(c);
    }

    @PutMapping("/update")
    public Chambre updateChambre(@RequestBody Chambre c) {
        return chambreService.updateChambre(c);
    }

    @GetMapping("/{id}")
    public Chambre getChambre(@PathVariable("id") Long idChambre) {
        return chambreService.retrieveChambre(idChambre);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteChambre(@PathVariable("id") Long idChambre) {
        //chambreService.removeChambre(idChambre);
    }
    @GetMapping("/byTypeAndCapacite/{type}/{capacite}")
    public List<Chambre> getChambresByTypeAndCapacite(@PathVariable TypeChambre type,
                                                      @PathVariable long capacite) {
        return chambreService.getChambresByTypeCAndBlocFoyerCapaciteFoyer(type, capacite);
    }
    @PutMapping("/affecterChambresABloc/{idBloc}")
    public ResponseEntity<?> affecterChambresABloc(
            @PathVariable long idBloc,
            @RequestBody List<Long> idChambres) {
        try {
            List<Chambre> chambres = chambreService.affecterChambresABloc(idChambres, idBloc);
            return ResponseEntity.ok(chambres);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    @PutMapping("/affecterChambresABloc2/{idBloc}")
    public Bloc affecterChambresABloc2(@RequestBody List<Long> idChambres, @PathVariable long idBloc) {
        return chambreService.affecterChambresABloc2(idChambres, idBloc);
    }
    @GetMapping("/parUniversite/{nomUniversite}")
    public List<Chambre> getChambresParNomUniversite(@PathVariable String nomUniversite) {
        return chambreService.getChambresParNomUniversite(nomUniversite);
    }
    @GetMapping("/parBlocEtType/{idBloc}/{typeC}")
    public List<Chambre> getChambresParBlocEtType(
            @PathVariable long idBloc,
            @PathVariable TypeChambre typeC) {
        return chambreService.getChambresParBlocEtType(idBloc, typeC);
    }
    @GetMapping("/nonReservees")
    public List<Chambre> getChambresNonReservees(
            @RequestParam String nomUniversite,
            @RequestParam TypeChambre type) {
        return chambreService.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }



}
