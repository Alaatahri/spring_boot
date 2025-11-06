package tn.esprit.spring.TPCafeAlaaTahri.services;

import tn.esprit.spring.TPCafeAlaaTahri.entities.Commande;

import java.util.List;

public interface ICommandeService {
    Commande addCommande(Commande c);

    List<Commande> saveCommandes(List<Commande> commandes);

    Commande selectCommandeById(long id);

    List<Commande> selectAllCommandes();

    void deleteCommande(Commande c);

    void deleteAllCommandes();

    void deleteCommandeById(long id);

    long countingCommandes();

    boolean verifCommandeById(long id);
}