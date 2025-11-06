package tn.esprit.spring.TPCafeAlaaTahri.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Article;
import tn.esprit.spring.TPCafeAlaaTahri.enumeration.TypeArticle;

import java.util.List;

@Repository
public interface IArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByType(TypeArticle type);

    List<Article> findByPrixGreaterThan(Float prix);

    List<Article> findByNomContaining(String nom);
}