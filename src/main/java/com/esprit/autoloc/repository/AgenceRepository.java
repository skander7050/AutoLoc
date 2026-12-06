package com.esprit.autoloc.repository;

import com.esprit.autoloc.domain.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Agences ayant au moins un contrat (Agence -> Vehicule -> Reservation -> Contrat)
    // dont le montant total est supérieur au montant donné ; Distinct évite les doublons
    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);
}
