package tn.esprit.spring.TPCafeAlaaTahri.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Adresse;
import tn.esprit.spring.TPCafeAlaaTahri.services.IAdresseService;

import java.util.List;

@RestController
@RequestMapping("/adresses")
public class AdresseController {

    @Autowired
    private IAdresseService adresseService;

    @GetMapping
    public List<Adresse> getAllAdresses() {
        return adresseService.selectAllAdresses();
    }

    @GetMapping("/{id}")
    public Adresse getAdresseById(@PathVariable Long id) {
        return adresseService.selectAdresseById(id);
    }

    @PostMapping
    public Adresse createAdresse(@RequestBody Adresse adresse) {
        return adresseService.addAdresse(adresse);
    }

    @PutMapping("/{id}")
    public Adresse updateAdresse(@PathVariable Long id, @RequestBody Adresse adresse) {
        adresse.setIdAdresse(id);
        return adresseService.addAdresse(adresse);
    }

    @DeleteMapping("/{id}")
    public void deleteAdresse(@PathVariable Long id) {
        adresseService.deleteAdresseById(id);
    }
}