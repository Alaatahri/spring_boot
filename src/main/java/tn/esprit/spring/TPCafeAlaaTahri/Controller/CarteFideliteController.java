package tn.esprit.spring.TPCafeAlaaTahri.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.CarteFidelite;
import tn.esprit.spring.TPCafeAlaaTahri.services.ICarteFideliteService;

import java.util.List;

@RestController
@RequestMapping("/cartes-fidelite")
public class CarteFideliteController {

    @Autowired
    private ICarteFideliteService carteFideliteService;

    @GetMapping
    public List<CarteFidelite> getAllCartesFidelite() {
        return carteFideliteService.selectAllCartesFidelite();
    }

    @GetMapping("/{id}")
    public CarteFidelite getCarteFideliteById(@PathVariable Long id) {
        return carteFideliteService.selectCarteFideliteById(id);
    }

    @PostMapping
    public CarteFidelite createCarteFidelite(@RequestBody CarteFidelite carteFidelite) {
        return carteFideliteService.addCarteFidelite(carteFidelite);
    }

    @PutMapping("/{id}")
    public CarteFidelite updateCarteFidelite(@PathVariable Long id, @RequestBody CarteFidelite carteFidelite) {
        carteFidelite.setIdCarteFidelite(id);
        return carteFideliteService.addCarteFidelite(carteFidelite);
    }

    @DeleteMapping("/{id}")
    public void deleteCarteFidelite(@PathVariable Long id) {
        carteFideliteService.deleteCarteFideliteById(id);
    }
}