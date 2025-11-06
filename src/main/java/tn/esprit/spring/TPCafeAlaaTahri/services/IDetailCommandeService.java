package tn.esprit.spring.TPCafeAlaaTahri.services;

import tn.esprit.spring.TPCafeAlaaTahri.entities.DetailCommande;

import java.util.List;

public interface IDetailCommandeService {
    DetailCommande addDetailCommande(DetailCommande d);

    List<DetailCommande> saveDetailsCommande(List<DetailCommande> details);

    DetailCommande selectDetailCommandeById(long id);

    List<DetailCommande> selectAllDetailsCommande();

    void deleteDetailCommande(DetailCommande d);

    void deleteAllDetailsCommande();

    void deleteDetailCommandeById(long id);

    long countingDetailsCommande();

    boolean verifDetailCommandeById(long id);
}