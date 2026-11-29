package com.esprit.autoloc.web.controller;

import com.esprit.autoloc.dto.ReservationResponseDTO;
import com.esprit.autoloc.dto.ReservationWithContratRequestDTO;
import com.esprit.autoloc.service.IReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @PutMapping("/{idReservation}/client")
    public ReservationResponseDTO affecterReservationAClient(@PathVariable Long idReservation,
                                                             @RequestParam String nom,
                                                             @RequestParam String prenom) {
        return reservationService.affecterReservationAClient(idReservation, nom, prenom);
    }

    @PostMapping("/avec-contrat")
    public ReservationResponseDTO creerReservationEtContratAssocie(@RequestBody ReservationWithContratRequestDTO requestDTO) {
        return reservationService.creerReservationEtContratAssocie(requestDTO);
    }
}
