package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDetailleDto;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProjetDetailleControllerTest {

    @Test
    void addAndUpdateMapDto() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        when(service.addProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));
        ProjetDetailleController controller = new ProjetDetailleController(service);
        ProjetDetailleDto dto = new ProjetDetailleDto(
                1L, "API", "Spring", 1000.0, LocalDate.of(2026, 12, 28));

        ProjetDetaille added = controller.addProjetDetaille(dto);
        ProjetDetaille updated = controller.updateProjetDetaille(dto);

        assertEquals("Spring", added.getTechnologie());
        assertEquals(1000.0, updated.getCoutProvisoire());
    }
}