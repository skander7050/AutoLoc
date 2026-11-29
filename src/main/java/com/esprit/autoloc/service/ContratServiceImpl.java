package com.esprit.autoloc.service;

import com.esprit.autoloc.domain.Contrat;
import com.esprit.autoloc.domain.Reservation;
import com.esprit.autoloc.dto.ContratDTO;
import com.esprit.autoloc.mapper.ContratMapper;
import com.esprit.autoloc.repository.ContratRepository;
import com.esprit.autoloc.repository.ReservationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final ContratRepository contratRepository;
    private final ReservationRepository reservationRepository;

    @Override
    @Transactional
    public ContratDTO affecterContratAReservation(LocalDate dateSignature, LocalDate dateDebut, LocalDate dateFin) {
        Contrat contrat = contratRepository.findFirstByDateSignature(dateSignature)
                .orElseThrow(() -> new EntityNotFoundException("Contrat introuvable pour la date de signature : " + dateSignature));
        Reservation reservation = reservationRepository.findFirstByDateDebutAndDateFin(dateDebut, dateFin)
                .orElseThrow(() -> new EntityNotFoundException("Réservation introuvable du " + dateDebut + " au " + dateFin));

        // OneToOne : une réservation ne peut avoir qu'un seul contrat
        if (reservation.getContrat() != null && !reservation.getContrat().getIdContrat().equals(contrat.getIdContrat())) {
            throw new IllegalStateException("La réservation " + reservation.getIdReservation() + " a déjà un contrat");
        }

        contrat.setReservation(reservation);
        reservation.setContrat(contrat);

        return ContratMapper.toDTO(contratRepository.save(contrat));
    }
}
