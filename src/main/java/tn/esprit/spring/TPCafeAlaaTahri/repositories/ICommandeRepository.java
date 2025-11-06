package tn.esprit.spring.TPCafeAlaaTahri.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Commande;
import tn.esprit.spring.TPCafeAlaaTahri.enumeration.StatusCommande;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ICommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByStatusCommande(StatusCommande status);

    List<Commande> findByDateCommandeBetween(LocalDate startDate, LocalDate endDate);

    List<Commande> findByClientId(Long Id);

    List<Commande> findByTotalCommandeGreaterThan(Float montant);
}