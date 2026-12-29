package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDto;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProjetControllerTest {

    @Test
    void addAndUpdateMapDto() {
        IProjetService service = mock(IProjetService.class);
        when(service.addProjet(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateProjet(any())).thenAnswer(i -> i.getArgument(0));
        ProjetController controller = new ProjetController(service);
        ProjetDto dto = new ProjetDto(1L, "DevOps");

        Projet added = controller.addProjet(dto);
        Projet updated = controller.updateProjet(dto);

        assertEquals("DevOps", added.getSujet());
        assertEquals(1L, updated.getId());
    }
}