package com.esprit.autoloc.service;

import com.esprit.autoloc.domain.Equipement;
import com.esprit.autoloc.domain.Maintenance;
import com.esprit.autoloc.domain.Vehicule;
import com.esprit.autoloc.dto.VehiculeDTO;
import com.esprit.autoloc.mapper.VehiculeMapper;
import com.esprit.autoloc.repository.EquipementRepository;
import com.esprit.autoloc.repository.MaintenanceRepository;
import com.esprit.autoloc.repository.VehiculeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;   // injection repository → service
    private final EquipementRepository equipementRepository;
    private final MaintenanceRepository maintenanceRepository;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    @Transactional
    public VehiculeDTO affecterVehiculeAEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Équipement introuvable : " + idEquipement));

        // Vehicule est le côté propriétaire du ManyToMany (@JoinTable)
        vehicule.getEquipements().add(equipement);
        equipement.getVehicules().add(vehicule);

        return VehiculeMapper.toDTO(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDTO affecterMaintenanceAvehicule(String description, String immatriculation) {
        Maintenance maintenance = maintenanceRepository.findFirstByDescription(description)
                .orElseThrow(() -> new EntityNotFoundException("Maintenance introuvable : " + description));
        Vehicule vehicule = vehiculeRepository.findByImmatriculation(immatriculation)
                .orElseThrow(() -> new EntityNotFoundException("Véhicule introuvable : " + immatriculation));

        // Maintenance est le côté propriétaire (porte la clé étrangère id_vehicule)
        maintenance.setVehicule(vehicule);
        maintenanceRepository.save(maintenance);
        if (!vehicule.getMaintenances().contains(maintenance)) {
            vehicule.getMaintenances().add(maintenance);
        }

        return VehiculeMapper.toDTO(vehicule);
    }
}
