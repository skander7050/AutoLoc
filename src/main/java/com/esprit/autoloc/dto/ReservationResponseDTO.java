package com.esprit.autoloc.dto;

import com.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

public record ReservationResponseDTO(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        Long idClient,
        String nomClient,
        String prenomClient,
        Long idVehicule,
        String immatriculationVehicule,
        ContratDTO contrat
) {
}
