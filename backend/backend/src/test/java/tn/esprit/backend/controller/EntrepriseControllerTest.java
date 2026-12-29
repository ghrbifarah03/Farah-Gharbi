package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class EntrepriseControllerTest {

    @Test
    void addAndUpdateMapDto() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        when(service.addEntreprise(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateEntreprise(any())).thenAnswer(i -> i.getArgument(0));
        EntrepriseController controller = new EntrepriseController(service);
        EntrepriseDto dto = new EntrepriseDto(1L, "Esprit", "Ariana");

        Entreprise added = controller.addEntreprise(dto);
        Entreprise updated = controller.updateEntreprise(dto);

        assertEquals("Esprit", added.getNom());
        assertEquals("Ariana", updated.getAdresse());
    }
}