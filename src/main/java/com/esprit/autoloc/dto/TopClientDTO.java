package com.esprit.autoloc.dto;

public record TopClientDTO(
        Long idClient,
        String nom,
        String prenom,
        Long nombreReservations
) {
}
