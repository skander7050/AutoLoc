package com.esprit.autoloc.dto;

import com.esprit.autoloc.domain.StatutReservation;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservationWithContratRequestDTO(
        // Réservation
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        // Contrat associé
        LocalDate dateSignature,
        BigDecimal montantTotal,
        boolean valide
) {
}
