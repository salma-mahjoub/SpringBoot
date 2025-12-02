package tn.esprit.spring.gestionfoyersalma.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.gestionfoyersalma.Entities.Bloc;
import tn.esprit.spring.gestionfoyersalma.Services.ServiceInterface.IBloc;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/bloc")
public class BlocController {
    IBloc blocService;

    @GetMapping("/retreiveBlocs")
    public List<Bloc> retrieveBlocs() {
        return blocService.retrieveBlocs();
    }

    @PostMapping("/add")
    public Bloc addBloc(@RequestBody Bloc b) {
        return blocService.addBloc(b);
    }

    @PutMapping("/update")
    public Bloc updateBloc(@RequestBody Bloc b) {
        return blocService.updateBloc(b);
    }

    @GetMapping("/{id}")
    public Bloc retrieveBloc(@PathVariable("id") Long idBloc) {
        return blocService.retrieveBloc(idBloc);
    }

    @DeleteMapping("/delete/{id}")
    public void removeBloc(@PathVariable("id") Long idBloc) {
        blocService.removeBloc(idBloc);
    }

    @GetMapping("/byUniversite/{nomUniversite}")
    public List<Bloc> getBlocsByUniversite(@PathVariable String nomUniversite) {
        return blocService.getBlocsByNomUniversite(nomUniversite);
    }


}
