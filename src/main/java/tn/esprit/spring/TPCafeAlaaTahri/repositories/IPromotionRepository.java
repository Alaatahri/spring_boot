package tn.esprit.spring.TPCafeAlaaTahri.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Promotion;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IPromotionRepository extends JpaRepository<Promotion, Long> {
    List<Promotion> findByDateDebutPromoAfter(LocalDate date);

    List<Promotion> findByDateFinPromoBefore(LocalDate date);

    List<Promotion> findByPourcentagePromo(String pourcentage);
}