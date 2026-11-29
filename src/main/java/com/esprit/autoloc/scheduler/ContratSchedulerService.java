package com.esprit.autoloc.scheduler;

import com.esprit.autoloc.domain.Contrat;
import com.esprit.autoloc.dto.ContratDTO;
import com.esprit.autoloc.mapper.ContratMapper;
import com.esprit.autoloc.repository.ContratRepository;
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
public class ContratSchedulerService {

    private final ContratRepository contratRepository;

    // Du lundi au vendredi à 7h00
    @Scheduled(cron = "0 0 7 * * MON-FRI")
    @Transactional(readOnly = true)
    public void identifierContratsArrivantAEcheance() {
        LocalDate aujourdhui = LocalDate.now();
        List<ContratDTO> contrats = contratRepository
                .findByValideTrueAndReservationDateFinBetween(aujourdhui, aujourdhui.plusDays(2))
                .stream()
                .map(ContratMapper::toDTO)
                .toList();

        log.info("{} contrat(s) arrivant à échéance sous 48 heures", contrats.size());
        contrats.forEach(c -> log.info("Contrat {} (réservation {}) arrive à échéance", c.idContrat(), c.idReservation()));
    }
}
