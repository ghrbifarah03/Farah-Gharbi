package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;
import tn.esprit.backend.service.impl.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ServicesTest {

    private final EntrepriseRepository entreprises = mock(EntrepriseRepository.class);
    private final EquipeRepository equipes = mock(EquipeRepository.class);
    private final ProjetRepository projets = mock(ProjetRepository.class);
    private final ProjetDetailleRepository details = mock(ProjetDetailleRepository.class);

    @Test
    void entrepriseCrud() {
        EntrepriseServiceImpl service = new EntrepriseServiceImpl(entreprises);
        Entreprise e = new Entreprise();
        when(entreprises.save(e)).thenReturn(e);
        when(entreprises.findById(1L)).thenReturn(Optional.of(e));

        assertSame(e, service.addEntreprise(e));
        assertSame(e, service.updateEntreprise(e));
        assertSame(e, service.getEntrepriseById(1L));
        assertTrue(service.getAllEntreprises().isEmpty());
        service.deleteEntreprise(1L);
        verify(entreprises).deleteById(1L);
    }

    @Test
    void equipeCrudEtAffectations() {
        EquipeServiceImpl service = new EquipeServiceImpl(equipes, entreprises, projets);
        Equipe e = new Equipe();
        Entreprise entreprise = new Entreprise();
        Projet projet = new Projet();
        when(equipes.save(e)).thenReturn(e);
        when(equipes.findById(1L)).thenReturn(Optional.of(e));
        when(entreprises.findById(2L)).thenReturn(Optional.of(entreprise));
        when(projets.findById(3L)).thenReturn(Optional.of(projet));

        assertSame(e, service.addEquipe(e));
        assertSame(e, service.updateEquipe(e));
        assertSame(e, service.getEquipeById(1L));
        assertTrue(service.getAllEquipes().isEmpty());
        assertTrue(service.getEquipesByEntreprise(2L).isEmpty());
        assertSame(entreprise, service.assignEquipeToEntreprise(1L, 2L).getEntreprise());
        assertTrue(service.assignEquipeToProjet(1L, 3L).getProjets().contains(projet));
        service.deleteEquipe(1L);
        verify(equipes).deleteById(1L);
    }

    @Test
    void projetCrud() {
        ProjetServiceImpl service = new ProjetServiceImpl(projets);
        Projet p = new Projet();
        when(projets.save(p)).thenReturn(p);
        when(projets.findById(1L)).thenReturn(Optional.of(p));

        assertSame(p, service.addProjet(p));
        assertSame(p, service.updateProjet(p));
        assertSame(p, service.getProjetById(1L));
        assertTrue(service.getAllProjets().isEmpty());
        service.deleteProjet(1L);
        verify(projets).deleteById(1L);
    }

    @Test
    void projetDetailleCrudEtAffectation() {
        ProjetDetailleServiceImpl service = new ProjetDetailleServiceImpl(details, projets);
        ProjetDetaille d = new ProjetDetaille();
        Projet projet = new Projet();
        when(details.save(d)).thenReturn(d);
        when(details.findById(1L)).thenReturn(Optional.of(d));
        when(projets.findById(2L)).thenReturn(Optional.of(projet));

        assertSame(d, service.addProjetDetaille(d));
        assertSame(d, service.updateProjetDetaille(d));
        assertSame(d, service.getProjetDetailleById(1L));
        assertTrue(service.getAllProjetsDetailles().isEmpty());
        assertTrue(service.getProjetDetaillesByProjet(2L).isEmpty());
        assertSame(projet, service.assignProjetDetailleToProjet(1L, 2L).getProjet());
        service.deleteProjetDetaille(1L);
        verify(details).deleteById(1L);
    }
}
