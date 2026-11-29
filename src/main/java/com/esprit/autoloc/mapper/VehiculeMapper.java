package com.esprit.autoloc.mapper;

import com.esprit.autoloc.domain.Equipement;
import com.esprit.autoloc.domain.Maintenance;
import com.esprit.autoloc.domain.Vehicule;
import com.esprit.autoloc.dto.MaintenanceDTO;
import com.esprit.autoloc.dto.VehiculeDTO;

public final class VehiculeMapper {

    private VehiculeMapper() {
    }

    public static VehiculeDTO toDTO(Vehicule vehicule) {
        return new VehiculeDTO(
                vehicule.getIdVehicule(),
                vehicule.getImmatriculation(),
                vehicule.getMarque(),
                vehicule.getModele(),
                vehicule.getCategorie(),
                vehicule.getTarifJournalier(),
                vehicule.getStatut(),
                vehicule.getEquipements().stream().map(Equipement::getLibelle).sorted().toList(),
                vehicule.getMaintenances().stream().map(VehiculeMapper::toDTO).toList()
        );
    }

    private static MaintenanceDTO toDTO(Maintenance maintenance) {
        return new MaintenanceDTO(
                maintenance.getIdMaintenance(),
                maintenance.getDateDebut(),
                maintenance.getDateFin(),
                maintenance.getDescription()
        );
    }
}
