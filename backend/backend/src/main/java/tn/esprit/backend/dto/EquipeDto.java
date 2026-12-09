package tn.esprit.backend.dto;

public record EquipeDto(Long id, String nom, String specialite, EntrepriseRef entreprise) {
    public record EntrepriseRef(Long id) {
    }
}