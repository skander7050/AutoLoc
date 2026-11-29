package com.esprit.autoloc.mapper;

import com.esprit.autoloc.domain.Client;
import com.esprit.autoloc.domain.Reservation;
import com.esprit.autoloc.domain.Vehicule;
import com.esprit.autoloc.dto.ReservationResponseDTO;

public final class ReservationMapper {

    private ReservationMapper() {
    }

    public static ReservationResponseDTO toDTO(Reservation reservation) {
        Client client = reservation.getClient();
        Vehicule vehicule = reservation.getVehicule();
        return new ReservationResponseDTO(
                reservation.getIdReservation(),
                reservation.getDateDebut(),
                reservation.getDateFin(),
                reservation.getStatut(),
                client != null ? client.getIdClient() : null,
                client != null ? client.getNom() : null,
                client != null ? client.getPrenom() : null,
                vehicule != null ? vehicule.getIdVehicule() : null,
                vehicule != null ? vehicule.getImmatriculation() : null,
                ContratMapper.toDTO(reservation.getContrat())
        );
    }
}
