package com.esprit.autoloc.dto;

import java.math.BigDecimal;

public record ChiffreAffairesAgenceDTO(
        Long idAgence,
        String nom,
        String ville,
        BigDecimal chiffreAffaires
) {
}
