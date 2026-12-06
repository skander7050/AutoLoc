package com.esprit.autoloc.repository;

import com.esprit.autoloc.domain.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ContratRepository extends JpaRepository<Contrat, Long> {
    Optional<Contrat> findFirstByDateSignature(LocalDate dateSignature);

    // Échéance d'un contrat = date de fin de la réservation associée
    List<Contrat> findByValideTrueAndReservationDateFinBetween(LocalDate debut, LocalDate fin);

    // Contrats d'un client identifié par son nom et son prénom (Contrat -> Reservation -> Client)
    List<Contrat> findByReservationClientNomAndReservationClientPrenom(String nom, String prenom);

    // Contrats valides dont l'échéance (date de fin de réservation) est entre deux dates
    @Query("""
            SELECT c FROM Contrat c
            WHERE c.valide = true
              AND c.reservation.dateFin BETWEEN :debut AND :limite
            ORDER BY c.reservation.dateFin ASC
            """)
    List<Contrat> findContratsArrivantAEcheance(@Param("debut") LocalDate debut,
                                                @Param("limite") LocalDate limite);

    // Contrats arrivant à échéance sous N heures.
    // dateFin est une LocalDate : la limite (maintenant + N heures) est ramenée au jour.
    default List<Contrat> findContratsArrivantAEcheanceSousNHeures(long heures) {
        LocalDateTime maintenant = LocalDateTime.now();
        return findContratsArrivantAEcheance(maintenant.toLocalDate(),
                maintenant.plusHours(heures).toLocalDate());
    }
}
