package tn.esprit.spring.TPCafeAlaaTahri.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.spring.TPCafeAlaaTahri.dto.AdresseResponse;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Adresse;
import tn.esprit.spring.TPCafeAlaaTahri.mapper.AdresseMapper;
import tn.esprit.spring.TPCafeAlaaTahri.repositories.IAdresseRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AdresseService implements IAdresseService {

    @Autowired
    private IAdresseRepository adresseRepository;

    @Override
    public Adresse addAdresse(Adresse a) {
        return adresseRepository.save(a);
    }

    @Override
    public List<Adresse> saveAdresses(List<Adresse> adresses) {
        return adresseRepository.saveAll(adresses);
    }

    @Override
    public Adresse selectAdresseById(long id) {
        Optional<Adresse> optionalAdresse = adresseRepository.findById(id);
        return optionalAdresse.orElse(null);
    }

    @Override
    public List<Adresse> selectAllAdresses() {
        return adresseRepository.findAll();
    }

    @Override
    public void deleteAdresse(Adresse a) {
        adresseRepository.delete(a);
    }

    @Override
    public void deleteAllAdresses() {
        adresseRepository.deleteAll();
    }

    @Override
    public void deleteAdresseById(long id) {
        adresseRepository.deleteById(id);
    }

    @Override
    public long countingAdresses() {
        return adresseRepository.count();
    }

    @Override
    public boolean verifAdresseById(long id) {
        return adresseRepository.existsById(id);
    }

    @Override
    public AdresseResponse ajouterProjet(AdresseResponse response) {
        // Conversion du DTO en entité
        AdresseMapper adresseMapper;
        Adresse adresseEntity = AdresseMapper.toEntity(response);

        // Sauvegarde dans la base
        Adresse savedAdresse = adresseRepository.save(adresseEntity);

        // Conversion de l'entité sauvegardée en DTO
        return AdresseMapper.toDto(savedAdresse);
    }

    @Override
    public AdresseResponse recupererParId(long id) {
        // Récupération de l'entité depuis la base
        Adresse adresse = adresseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Adresse non trouvée avec l'id: " + id));

        // Conversion en DTO
        return AdresseMapper.toDto(adresse);
    }
};