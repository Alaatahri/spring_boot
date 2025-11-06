package tn.esprit.spring.TPCafeAlaaTahri.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@EqualsAndHashCode
@Table(name = "Carte_Fidelite")
public class CarteFidelite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idCarteFidelite;

    @Column(name = "points_accumules")
    Integer pointsAccumules;

    @Column(name = "date_creation")
    LocalDate dateCreation;

    @OneToOne
    @JoinColumn(name = "client_id")
    Client client;
}