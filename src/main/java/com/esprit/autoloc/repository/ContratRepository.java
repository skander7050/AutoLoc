package com.esprit.autoloc.repository;

import com.esprit.autoloc.domain.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ContratRepository extends JpaRepository<Contrat, Long> {
    Optional<Contrat> findFirstByDateSignature(LocalDate dateSignature);

    // Échéance d'un contrat = date de fin de la réservation associée
    List<Contrat> findByValideTrueAndReservationDateFinBetween(LocalDate debut, LocalDate fin);

    // Contrats d'un client identifié par son nom et son prénom (Contrat -> Reservation -> Client)
    List<Contrat> findByReservationClientNomAndReservationClientPrenom(String nom, String prenom);
}
