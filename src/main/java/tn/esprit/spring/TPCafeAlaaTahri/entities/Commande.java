package tn.esprit.spring.TPCafeAlaaTahri.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.esprit.spring.TPCafeAlaaTahri.enumeration.StatusCommande;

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
@Table(name = "Commande")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idCommande;

    @Column(name = "date_commande")
    LocalDate dateCommande;

    @Column(name = "total_commande")
    Float totalCommande;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_commande")
    StatusCommande statusCommande;

    @ManyToOne
    @JoinColumn(name = "client_id")
    Client client;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL)
    @ToString.Exclude
    @Builder.Default
    List<DetailCommande> detailCommandes = new ArrayList<>();
}