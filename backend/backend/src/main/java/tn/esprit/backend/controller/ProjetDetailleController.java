package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.dto.ProjetDetailleDto;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin({"http://localhost:4200", "http://localhost:30080"})
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

   @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(@RequestBody ProjetDetailleDto dto) {
        return projetDetailleService.addProjetDetaille(toEntity(dto));
    }

    @PutMapping("/update")
    public ProjetDetaille updateProjetDetaille(@RequestBody ProjetDetailleDto dto) {
        return projetDetailleService.updateProjetDetaille(toEntity(dto));
    }

    private ProjetDetaille toEntity(ProjetDetailleDto dto) {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setId(dto.id());
        projetDetaille.setDescription(dto.description());
        projetDetaille.setTechnologie(dto.technologie());
        projetDetaille.setCoutProvisoire(dto.coutProvisoire());
        projetDetaille.setDateDebut(dto.dateDebut());
        return projetDetaille;
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }
}
