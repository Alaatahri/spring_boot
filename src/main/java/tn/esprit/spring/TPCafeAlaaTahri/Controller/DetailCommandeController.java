package tn.esprit.spring.TPCafeAlaaTahri.Controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.DetailCommande;
import tn.esprit.spring.TPCafeAlaaTahri.services.IDetailCommandeService;

import java.util.List;

@RestController
@RequestMapping("/details-commande")
public class DetailCommandeController {

    private final IDetailCommandeService detailCommandeService;

    public DetailCommandeController(IDetailCommandeService detailCommandeService) {
        this.detailCommandeService = detailCommandeService;
    }

    @GetMapping
    public List<DetailCommande> getAllDetailsCommande() {
        return detailCommandeService.selectAllDetailsCommande();
    }

    @GetMapping("/{id}")
    public DetailCommande getDetailCommandeById(@PathVariable Long id) {
        return detailCommandeService.selectDetailCommandeById(id);
    }

    @PostMapping
    public DetailCommande createDetailCommande(@RequestBody DetailCommande detailCommande) {
        return detailCommandeService.addDetailCommande(detailCommande);
    }

    @PutMapping("/{id}")
    public DetailCommande updateDetailCommande(@PathVariable Long id, @RequestBody DetailCommande detailCommande) {
        detailCommande.setIdDetailCommande(id);
        return detailCommandeService.addDetailCommande(detailCommande);
    }

    @DeleteMapping("/{id}")
    public void deleteDetailCommande(@PathVariable Long id) {
        detailCommandeService.deleteDetailCommandeById(id);
    }
}