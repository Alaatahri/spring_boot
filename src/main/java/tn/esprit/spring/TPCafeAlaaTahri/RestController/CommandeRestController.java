package tn.esprit.spring.TPCafeAlaaTahri.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Commande;
import tn.esprit.spring.TPCafeAlaaTahri.services.ICommandeService;

import java.util.List;

@RestController
@RequestMapping("/commandes")
public class CommandeRestController {
    @Autowired
    private ICommandeService commandeService;

    @GetMapping
    public List<Commande> GETallCommande() {
        return commandeService.selectAllCommandes();
    }

    @PostMapping
    public Commande PostCommande(@RequestBody Commande commande) {
        return commandeService.addCommande(commande);
    }

    @PostMapping("/addlist")
    public List<Commande> PutallCommande(@RequestBody List<Commande> commandes) {
        return commandeService.saveCommandes(commandes);
    }

    @GetMapping("/{id}")
    public Commande GetCommandeById(@PathVariable long id) {
        return commandeService.selectCommandeById(id);
    }

    @GetMapping("/selectedId")
    public Commande GetSelectedCommandeById(@RequestParam long id) {
        return commandeService.selectCommandeById(id);
    }

    @DeleteMapping("/{id}")
    public void DeleteCommandeById(@PathVariable long id) {
        commandeService.deleteCommandeById(id);
    }

    @DeleteMapping("/all")
    public void DeleteAllCommande() {
        commandeService.deleteAllCommandes();
    }

    @DeleteMapping("/del")
    public void DeleteAllCommandeById(@RequestBody Commande commande) {
        commandeService.deleteCommande(commande);
    }

    @GetMapping("/count")
    public long GetAllCommandeCount() {
        return commandeService.countingCommandes();
    }
}