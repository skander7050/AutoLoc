package com.esprit.autoloc.dto;

import com.esprit.autoloc.domain.CategorieVehicule;
import com.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        List<String> equipements,
        List<MaintenanceDTO> maintenances
) {
}
