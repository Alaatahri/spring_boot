package tn.esprit.spring.TPCafeAlaaTahri.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Client;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IClientRepository extends JpaRepository<Client, Long> {
    List<Client> findByNom(String nom);

    List<Client> findByDateNaissanceAfter(LocalDate date);

    List<Client> findByNomAndPrenom(String nom, String prenom);
}