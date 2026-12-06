package com.esprit.autoloc.repository;

import com.esprit.autoloc.domain.Agence;
import com.esprit.autoloc.dto.ChiffreAffairesAgenceDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Agences ayant au moins un contrat (Agence -> Vehicule -> Reservation -> Contrat)
    // dont le montant total est supérieur au montant donné ; Distinct évite les doublons
    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);

    // Chiffre d'affaires par agence = somme des montants des contrats valides.
    // LEFT JOIN + COALESCE : les agences sans contrat apparaissent avec 0.
    @Query("""
            SELECT new com.esprit.autoloc.dto.ChiffreAffairesAgenceDTO(
                a.idAgence, a.nom, a.ville, COALESCE(SUM(c.montantTotal), 0))
            FROM Agence a
            LEFT JOIN a.vehicules v
            LEFT JOIN v.reservations r
            LEFT JOIN r.contrat c ON c.valide = true
            GROUP BY a.idAgence, a.nom, a.ville
            ORDER BY COALESCE(SUM(c.montantTotal), 0) DESC
            """)
    List<ChiffreAffairesAgenceDTO> calculerChiffreAffairesParAgence();
}
