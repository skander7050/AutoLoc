package com.esprit.autoloc.repository;

import com.esprit.autoloc.domain.CategorieVehicule;
import com.esprit.autoloc.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    Optional<Vehicule> findByImmatriculation(String immatriculation);

    // Véhicules d'une ville et d'une catégorie, hors maintenance, sans réservation
    // (non annulée) qui chevauche la période [dateDebut, dateFin].
    // Deux périodes se chevauchent si r.dateDebut <= dateFin ET r.dateFin >= dateDebut.
    @Query("""
            SELECT v FROM Vehicule v
            WHERE v.agence.ville = :ville
              AND v.categorie = :categorie
              AND v.statut <> com.esprit.autoloc.domain.StatutVehicule.MAINTENANCE
              AND NOT EXISTS (
                  SELECT r FROM Reservation r
                  WHERE r.vehicule = v
                    AND r.statut <> com.esprit.autoloc.domain.StatutReservation.ANNULEE
                    AND r.dateDebut <= :dateFin
                    AND r.dateFin >= :dateDebut
              )
            """)
    List<Vehicule> findVehiculesDisponibles(@Param("ville") String ville,
                                            @Param("categorie") CategorieVehicule categorie,
                                            @Param("dateDebut") LocalDate dateDebut,
                                            @Param("dateFin") LocalDate dateFin);
}
