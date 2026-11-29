package com.esprit.autoloc.dto;

import java.time.LocalDate;

public record MaintenanceDTO(
        Long idMaintenance,
        LocalDate dateDebut,
        LocalDate dateFin,
        String description
) {
}
