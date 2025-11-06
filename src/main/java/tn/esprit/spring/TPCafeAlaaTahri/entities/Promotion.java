package tn.esprit.spring.TPCafeAlaaTahri.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode
@Table(name = "Promotion")
public class Promotion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idPromotion;

    @Column(name = "pourcentage_promo")
    String pourcentagePromo;

    @Column(name = "date_debut_promo")
    LocalDate dateDebutPromo;

    @Column(name = "date_fin_promo")
    LocalDate dateFinPromo;

    @ManyToMany(mappedBy = "promotions")
    @ToString.Exclude
    @Builder.Default
    List<Article> articles = new ArrayList<>();


    public void addArticle(Article article) {
        if (article != null && !articles.contains(article)) {
            articles.add(article);
            article.getPromotions().add(this);
        }
    }

    public void removeArticle(Article article) {
        if (article != null) {
            articles.remove(article);
            article.getPromotions().remove(this);
        }
    }
}