package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.dto.EntrepriseDto;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin({"http://localhost:4200", "http://localhost:30080"})
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public Entreprise addEntreprise(@RequestBody EntrepriseDto dto) {
        return entrepriseService.addEntreprise(toEntity(dto));
    }

    @PutMapping("/update")
    public Entreprise updateEntreprise(@RequestBody EntrepriseDto dto) {
        return entrepriseService.updateEntreprise(toEntity(dto));
    }

    private Entreprise toEntity(EntrepriseDto dto) {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(dto.id());
        entreprise.setNom(dto.nom());
        entreprise.setAdresse(dto.adresse());
        return entreprise;
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public Entreprise getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @GetMapping("/all")
    public List<Entreprise> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }
}
