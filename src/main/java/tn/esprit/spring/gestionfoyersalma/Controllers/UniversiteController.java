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
    public ResponseEntity<?> affecterFoyerAUniversite(
            @PathVariable long idFoyer,
            @PathVariable String nomUniversite) {
        try {
            Universite u = universiteService.affecterFoyerAUniversite(idFoyer, nomUniversite);
            return ResponseEntity.ok(u);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
    @PutMapping("/desaffecterFoyerAUniversite/{idUniversite}")
    public ResponseEntity<?> desaffecterFoyerAUniversite(@PathVariable long idUniversite) {
        try {
            Universite u = universiteService.desaffecterFoyerAUniversite(idUniversite);
            return ResponseEntity.ok(u);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


}

