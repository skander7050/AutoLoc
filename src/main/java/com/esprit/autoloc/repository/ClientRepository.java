package com.esprit.autoloc.repository;

import com.esprit.autoloc.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findFirstByNomAndPrenom(String nom, String prenom);
}
