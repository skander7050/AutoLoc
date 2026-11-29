package com.esprit.autoloc.service;

import com.esprit.autoloc.domain.Client;
import com.esprit.autoloc.domain.Contrat;
import com.esprit.autoloc.domain.Reservation;
import com.esprit.autoloc.domain.StatutReservation;
import com.esprit.autoloc.dto.ReservationResponseDTO;
import com.esprit.autoloc.dto.ReservationWithContratRequestDTO;
import com.esprit.autoloc.mapper.ReservationMapper;
import com.esprit.autoloc.repository.ClientRepository;
import com.esprit.autoloc.repository.ContratRepository;
import com.esprit.autoloc.repository.ReservationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final ContratRepository contratRepository;

    @Override
    @Transactional
    public ReservationResponseDTO affecterReservationAClient(Long idReservation, String nom, String prenom) {
        Reservation reservation = reservationRepository.findById(idReservation)
                .orElseThrow(() -> new EntityNotFoundException("Réservation introuvable : " + idReservation));
        Client client = clientRepository.findFirstByNomAndPrenom(nom, prenom)
                .orElseThrow(() -> new EntityNotFoundException("Client introuvable : " + nom + " " + prenom));

        // Reservation est le côté propriétaire de l'association
        reservation.setClient(client);
        client.getReservations().add(reservation);

        return ReservationMapper.toDTO(reservationRepository.save(reservation));
    }

    @Override
    @Transactional
    public ReservationResponseDTO creerReservationEtContratAssocie(ReservationWithContratRequestDTO requestDTO) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(requestDTO.dateDebut());
        reservation.setDateFin(requestDTO.dateFin());
        reservation.setStatut(requestDTO.statut() != null ? requestDTO.statut() : StatutReservation.EN_ATTENTE);
        reservation = reservationRepository.save(reservation);

        Contrat contrat = new Contrat();
        contrat.setDateSignature(requestDTO.dateSignature());
        contrat.setMontantTotal(requestDTO.montantTotal());
        contrat.setValide(requestDTO.valide());
        // Contrat est le côté propriétaire (porte la clé étrangère id_reservation)
        contrat.setReservation(reservation);
        reservation.setContrat(contratRepository.save(contrat));

        return ReservationMapper.toDTO(reservation);
    }
}
