package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.*;
import tn.esprit.backend.service.*;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ControllersCrudTest {

    @Test
    void entreprise() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        EntrepriseController c = new EntrepriseController(service);
        c.addEntreprise(new EntrepriseDto(1L, "a", "b"));
        c.updateEntreprise(new EntrepriseDto(1L, "a", "b"));
        c.getEntrepriseById(1L);
        c.getAllEntreprises();
        c.deleteEntreprise(1L);
        verify(service).addEntreprise(any());
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void equipe() {
        IEquipeService service = mock(IEquipeService.class);
        EquipeController c = new EquipeController(service);
        c.getEquipeById(1L);
        c.getAllEquipes();
        c.getEquipesByEntreprise(2L);
        c.assignEquipeToEntreprise(1L, 2L);
        c.assignEquipeToProjet(1L, 3L);
        c.deleteEquipe(1L);
        verify(service).assignEquipeToProjet(1L, 3L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void projet() {
        IProjetService service = mock(IProjetService.class);
        ProjetController c = new ProjetController(service);
        c.addProjet(new ProjetDto(1L, "s"));
        c.updateProjet(new ProjetDto(1L, "s"));
        c.getProjetById(1L);
        c.getAllProjets();
        c.deleteProjet(1L);
        verify(service).addProjet(any());
        verify(service).deleteProjet(1L);
    }

    @Test
    void projetDetaille() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        ProjetDetailleController c = new ProjetDetailleController(service);
        ProjetDetailleDto dto = new ProjetDetailleDto(1L, "d", "t", 10.0, null);
        c.addProjetDetaille(dto);
        c.updateProjetDetaille(dto);
        c.getProjetDetailleById(1L);
        c.getAllProjetsDetailles();
        c.getProjetDetaillesByProjet(2L);
        c.assignProjetDetailleToProjet(1L, 2L);
        c.deleteProjetDetaille(1L);
        verify(service).addProjetDetaille(any());
        verify(service).deleteProjetDetaille(1L);
    }
}
