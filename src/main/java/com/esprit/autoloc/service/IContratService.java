package com.esprit.autoloc.service;

import com.esprit.autoloc.dto.ContratDTO;

import java.time.LocalDate;

public interface IContratService {
    ContratDTO affecterContratAReservation(LocalDate dateSignature, LocalDate dateDebut, LocalDate dateFin);
}
