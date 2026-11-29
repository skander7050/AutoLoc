package com.esprit.autoloc.service;

import com.esprit.autoloc.dto.ReservationResponseDTO;
import com.esprit.autoloc.dto.ReservationWithContratRequestDTO;

public interface IReservationService {
    ReservationResponseDTO affecterReservationAClient(Long idReservation, String nom, String prenom);
    ReservationResponseDTO creerReservationEtContratAssocie(ReservationWithContratRequestDTO requestDTO);
}
