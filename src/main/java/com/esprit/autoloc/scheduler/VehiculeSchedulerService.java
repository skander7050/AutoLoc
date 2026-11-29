package com.esprit.autoloc.scheduler;

import com.esprit.autoloc.domain.Reservation;
import com.esprit.autoloc.domain.StatutReservation;
import com.esprit.autoloc.domain.StatutVehicule;
import com.esprit.autoloc.domain.Vehicule;
import com.esprit.autoloc.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeSchedulerService {

    private final ReservationRepository reservationRepository;

    // Tous les jours à 1h00
    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void cloturerLocationsTerminees() {
        // Locations confirmées dont la date de fin est passée
        List<Reservation> terminees = reservationRepository
                .findByStatutAndDateFinBefore(StatutReservation.CONFIRMEE, LocalDate.now());

        for (Reservation reservation : terminees) {
            reservation.setStatut(StatutReservation.TERMINEE);
            Vehicule vehicule = reservation.getVehicule();
            // Un véhicule en maintenance garde son statut
            if (vehicule != null && vehicule.getStatut() == StatutVehicule.LOUE) {
                vehicule.setStatut(StatutVehicule.DISPONIBLE);
            }
        }

        log.info("{} location(s) clôturée(s)", terminees.size());
    }
}
