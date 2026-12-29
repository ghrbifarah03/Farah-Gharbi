package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;
import tn.esprit.backend.dto.ProjetDto;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin({"http://localhost:4200", "http://localhost:30080"})
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    public Projet addProjet(@RequestBody ProjetDto dto) {
        return projetService.addProjet(toEntity(dto));
    }

    @PutMapping("/update")
    public Projet updateProjet(@RequestBody ProjetDto dto) {
        return projetService.updateProjet(toEntity(dto));
    }

    private Projet toEntity(ProjetDto dto) {
        Projet projet = new Projet();
        projet.setId(dto.id());
        projet.setSujet(dto.sujet());
        return projet;
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public Projet getProjetById(@PathVariable Long id) {
        return projetService.getProjetById(id);
    }

    @GetMapping("/all")
    public List<Projet> getAllProjets() {
        return projetService.getAllProjets();
    }
}
