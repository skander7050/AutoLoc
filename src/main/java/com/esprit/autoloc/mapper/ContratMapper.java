package com.esprit.autoloc.mapper;

import com.esprit.autoloc.domain.Contrat;
import com.esprit.autoloc.dto.ContratDTO;

public final class ContratMapper {

    private ContratMapper() {
    }

    public static ContratDTO toDTO(Contrat contrat) {
        if (contrat == null) {
            return null;
        }
        return new ContratDTO(
                contrat.getIdContrat(),
                contrat.getDateSignature(),
                contrat.getMontantTotal(),
                contrat.isValide(),
                contrat.getReservation() != null ? contrat.getReservation().getIdReservation() : null
        );
    }
}
