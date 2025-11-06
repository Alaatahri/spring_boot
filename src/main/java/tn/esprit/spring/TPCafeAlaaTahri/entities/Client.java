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
@Table(name = "Client")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "nom")
    String nom;

    @Column(name = "prenom")
    String prenom;

    @Column(name = "dateNaissance")
    LocalDate dateNaissance;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)

    List<Commande> commandes = new ArrayList<>();

    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL)
    CarteFidelite carteFidelite;
}