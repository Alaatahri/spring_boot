package tn.esprit.spring.TPCafeAlaaTahri.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.spring.TPCafeAlaaTahri.entities.CarteFidelite;
import tn.esprit.spring.TPCafeAlaaTahri.repositories.ICarteFideliteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CarteFideliteService implements ICarteFideliteService {

    @Autowired
    private ICarteFideliteRepository carteFideliteRepository;

    @Override
    public CarteFidelite addCarteFidelite(CarteFidelite c) {
        return carteFideliteRepository.save(c);
    }

    @Override
    public List<CarteFidelite> saveCartesFidelite(List<CarteFidelite> cartes) {
        return carteFideliteRepository.saveAll(cartes);
    }

    @Override
    public CarteFidelite selectCarteFideliteById(long id) {
        Optional<CarteFidelite> optionalCarte = carteFideliteRepository.findById(id);
        return optionalCarte.orElse(null);
    }

    @Override
    public List<CarteFidelite> selectAllCartesFidelite() {
        return carteFideliteRepository.findAll();
    }

    @Override
    public void deleteCarteFidelite(CarteFidelite c) {
        carteFideliteRepository.delete(c);
    }

    @Override
    public void deleteAllCartesFidelite() {
        carteFideliteRepository.deleteAll();
    }

    @Override
    public void deleteCarteFideliteById(long id) {
        carteFideliteRepository.deleteById(id);
    }

    @Override
    public long countingCartesFidelite() {
        return carteFideliteRepository.count();
    }

    @Override
    public boolean verifCarteFideliteById(long id) {
        return carteFideliteRepository.existsById(id);
    }
}