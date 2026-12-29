package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EquipeDto;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class EquipeControllerTest {

    @Test
    void addAndUpdateMapDto() {
        IEquipeService service = mock(IEquipeService.class);
        when(service.addEquipe(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateEquipe(any())).thenAnswer(i -> i.getArgument(0));
        EquipeController controller = new EquipeController(service);

        Equipe added = controller.addEquipe(
                new EquipeDto(1L, "A", "Java", new EquipeDto.EntrepriseRef(5L)));
        Equipe updated = controller.updateEquipe(
                new EquipeDto(2L, "B", "Web", null));

        assertEquals(5L, added.getEntreprise().getId());
        assertNull(updated.getEntreprise());
    }
}