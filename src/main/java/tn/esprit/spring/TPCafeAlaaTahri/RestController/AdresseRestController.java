package tn.esprit.spring.TPCafeAlaaTahri.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.dto.AdresseResponse;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Adresse;
import tn.esprit.spring.TPCafeAlaaTahri.mapper.AdresseMapper;
import tn.esprit.spring.TPCafeAlaaTahri.services.IAdresseService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/adresses")
public class AdresseRestController {

    @Autowired
    private IAdresseService adresseService;

    @Autowired
    private AdresseMapper adresseMapper;

    @GetMapping
    public List<AdresseResponse> GETallAdresse() {
        return adresseService.selectAllAdresses()
                .stream()
                .map(adresseMapper::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public AdresseResponse GetAdresseById(@PathVariable long id) {
        Adresse adresse = adresseService.selectAdresseById(id);
        return adresseMapper.toDto(adresse);
    }

    @GetMapping("/selectedId")
    public AdresseResponse GetSelectedAdresseById(@RequestParam long id) {
        Adresse adresse = adresseService.selectAdresseById(id);
        return adresseMapper.toDto(adresse);
    }

    // Les autres méthodes peuvent rester avec l'entité si elles reçoivent ou modifient des données
    @PostMapping
    public Adresse PostAdresse(@RequestBody Adresse adresse) {
        return adresseService.addAdresse(adresse);
    }

    @PostMapping("/addlist")
    public List<Adresse> PutallAdresse(@RequestBody List<Adresse> adresse) {
        return adresseService.saveAdresses(adresse);
    }

    @DeleteMapping("/{id}")
    public void DeleteAdresseById(@PathVariable long id) {
        adresseService.deleteAdresseById(id);
    }

    @DeleteMapping("/all")
    public void DeleteAllAdresse() {
        adresseService.deleteAllAdresses();
    }

    @DeleteMapping("/del")
    public void DeleteAllAdresseById(@RequestBody Adresse adresse) {
        adresseService.deleteAdresse(adresse);
    }

    @GetMapping("/count")
    public long GetAllAdresseCount() {
        return adresseService.countingAdresses();
    }
}