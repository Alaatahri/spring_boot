package tn.esprit.spring.TPCafeAlaaTahri.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.spring.TPCafeAlaaTahri.enumeration.TypeArticle;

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
@Table(name = "Article")
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idArticle;

    @Column(name = "nom")
    String nom;

    @Column(name = "prix")
    Float prix;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    TypeArticle type;

    @OneToMany(mappedBy = "article", cascade = CascadeType.ALL)
    @ToString.Exclude
    @Builder.Default
    List<DetailCommande> detailCommandes = new ArrayList<>();


    @ManyToMany
    @JoinTable(
            name = "article_promotion",
            joinColumns = @JoinColumn(name = "article_id"),
            inverseJoinColumns = @JoinColumn(name = "promotion_id")
    )
    @ToString.Exclude
    @Builder.Default
    List<Promotion> promotions = new ArrayList<>();


    public void addPromotion(Promotion promotion) {
        if (promotion != null && !promotions.contains(promotion)) {
            promotions.add(promotion);
            promotion.getArticles().add(this);
        }
    }

    public void removePromotion(Promotion promotion) {
        if (promotion != null) {
            promotions.remove(promotion);
            promotion.getArticles().remove(this);
        }
    }
}