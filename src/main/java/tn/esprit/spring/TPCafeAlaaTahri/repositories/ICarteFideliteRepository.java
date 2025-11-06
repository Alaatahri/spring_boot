package tn.esprit.spring.TPCafeAlaaTahri.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.TPCafeAlaaTahri.entities.CarteFidelite;

import java.util.List;

@Repository
public interface ICarteFideliteRepository extends JpaRepository<CarteFidelite, Long> {
    List<CarteFidelite> findByPointsAccumulesGreaterThan(Integer points);

    CarteFidelite findByClientId(Long id);
}