package tn.esprit.spring.TPCafeAlaaTahri.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode
@Table(name = "Detail_Commande")
public class DetailCommande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idDetailCommande;

    @Column(name = "quantite")
    Integer quantite;

    @Column(name = "sous_total_detail")
    Float sousTotalDetail;

    @Column(name = "sous_total_promo")
    Float sousTotalPromo;

    @ManyToOne
    @JoinColumn(name = "commande_id")
    Commande commande;

    @ManyToOne
    @JoinColumn(name = "article_id")
    Article article;
}