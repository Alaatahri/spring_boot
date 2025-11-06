package tn.esprit.spring.TPCafeAlaaTahri.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.spring.TPCafeAlaaTahri.entities.DetailCommande;
import tn.esprit.spring.TPCafeAlaaTahri.repositories.IDetailCommandeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DetailCommandeService implements IDetailCommandeService {

    @Autowired
    private IDetailCommandeRepository detailCommandeRepository;

    @Override
    public DetailCommande addDetailCommande(DetailCommande d) {
        return detailCommandeRepository.save(d);
    }

    @Override
    public List<DetailCommande> saveDetailsCommande(List<DetailCommande> details) {
        return detailCommandeRepository.saveAll(details);
    }

    @Override
    public DetailCommande selectDetailCommandeById(long id) {
        Optional<DetailCommande> optionalDetail = detailCommandeRepository.findById(id);
        return optionalDetail.orElse(null);
    }

    @Override
    public List<DetailCommande> selectAllDetailsCommande() {
        return detailCommandeRepository.findAll();
    }

    @Override
    public void deleteDetailCommande(DetailCommande d) {
        detailCommandeRepository.delete(d);
    }

    @Override
    public void deleteAllDetailsCommande() {
        detailCommandeRepository.deleteAll();
    }

    @Override
    public void deleteDetailCommandeById(long id) {
        detailCommandeRepository.deleteById(id);
    }

    @Override
    public long countingDetailsCommande() {
        return detailCommandeRepository.count();
    }

    @Override
    public boolean verifDetailCommandeById(long id) {
        return detailCommandeRepository.existsById(id);
    }
}