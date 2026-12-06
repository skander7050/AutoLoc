package com.esprit.autoloc.repository;

import com.esprit.autoloc.domain.Client;
import com.esprit.autoloc.dto.TopClientDTO;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findFirstByNomAndPrenom(String nom, String prenom);

    // Clients classés par nombre de réservations (décroissant).
    // JPQL n'a pas de LIMIT : le nombre de résultats est fixé par le Pageable.
    @Query("""
            SELECT new com.esprit.autoloc.dto.TopClientDTO(
                c.idClient, c.nom, c.prenom, COUNT(r))
            FROM Client c
            JOIN c.reservations r
            GROUP BY c.idClient, c.nom, c.prenom
            ORDER BY COUNT(r) DESC
            """)
    List<TopClientDTO> findClientsParNombreReservations(Pageable pageable);

    default List<TopClientDTO> findTop5ClientsParNombreReservations() {
        return findClientsParNombreReservations(PageRequest.of(0, 5));
    }
}
