package tn.esprit.spring.TPCafeAlaaTahri.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.TPCafeAlaaTahri.entities.DetailCommande;

import java.util.List;

@Repository
public interface IDetailCommandeRepository extends JpaRepository<DetailCommande, Long> {
    List<DetailCommande> findByQuantiteGreaterThan(Integer quantite);
}