package tn.esprit.spring.TPCafeAlaaTahri.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.DetailCommande;
import tn.esprit.spring.TPCafeAlaaTahri.services.IDetailCommandeService;

import java.util.List;

@RestController
@RequestMapping("/detailcommandes")
public class DetailCommandeRestController {
    @Autowired
    private IDetailCommandeService detailCommandeService;

    @GetMapping
    public List<DetailCommande> GETallDetailCommande() {
        return detailCommandeService.selectAllDetailsCommande();
    }

    @PostMapping
    public DetailCommande PostDetailCommande(@RequestBody DetailCommande detailCommande) {
        return detailCommandeService.addDetailCommande(detailCommande);
    }

    @PostMapping("/addlist")
    public List<DetailCommande> PutallDetailCommande(@RequestBody List<DetailCommande> detailCommandes) {
        return detailCommandeService.saveDetailsCommande(detailCommandes);
    }

    @GetMapping("/{id}")
    public DetailCommande GetDetailCommandeById(@PathVariable long id) {
        return detailCommandeService.selectDetailCommandeById(id);
    }

    @GetMapping("/selectedId")
    public DetailCommande GetSelectedDetailCommandeById(@RequestParam long id) {
        return detailCommandeService.selectDetailCommandeById(id);
    }

    @DeleteMapping("/{id}")
    public void DeleteDetailCommandeById(@PathVariable long id) {
        detailCommandeService.deleteDetailCommandeById(id);
    }

    @DeleteMapping("/all")
    public void DeleteAllDetailCommande() {
        detailCommandeService.deleteAllDetailsCommande();
    }

    @DeleteMapping("/del")
    public void DeleteAllDetailCommandeById(@RequestBody DetailCommande detailCommande) {
        detailCommandeService.deleteDetailCommande(detailCommande);
    }

    @GetMapping("/count")
    public long GetAllDetailCommandeCount() {
        return detailCommandeService.countingDetailsCommande();
    }
}