package tn.esprit.spring.TPCafeAlaaTahri.services;

import tn.esprit.spring.TPCafeAlaaTahri.dto.AdresseResponse;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Adresse;

import java.util.List;

public interface IAdresseService {
    Adresse addAdresse(Adresse a);

    List<Adresse> saveAdresses(List<Adresse> adresses);

    Adresse selectAdresseById(long id);

    List<Adresse> selectAllAdresses();

    void deleteAdresse(Adresse a);

    void deleteAllAdresses();

    void deleteAdresseById(long id);

    long countingAdresses();

    boolean verifAdresseById(long id);

    AdresseResponse ajouterProjet(AdresseResponse Response);

    AdresseResponse recupererParId(long id);
}