package tn.esprit.spring.TPCafeAlaaTahri.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Adresse;

@Repository
public interface IAdresseRepository extends JpaRepository<Adresse, Long> {
    Adresse findByVille(String ville);
}