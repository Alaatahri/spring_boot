package tn.esprit.spring.TPCafeAlaaTahri.services;

import tn.esprit.spring.TPCafeAlaaTahri.entities.CarteFidelite;

import java.util.List;

public interface ICarteFideliteService {
    CarteFidelite addCarteFidelite(CarteFidelite c);

    List<CarteFidelite> saveCartesFidelite(List<CarteFidelite> cartes);

    CarteFidelite selectCarteFideliteById(long id);

    List<CarteFidelite> selectAllCartesFidelite();

    void deleteCarteFidelite(CarteFidelite c);

    void deleteAllCartesFidelite();

    void deleteCarteFideliteById(long id);

    long countingCartesFidelite();

    boolean verifCarteFideliteById(long id);
}