package tn.esprit.spring.TPCafeAlaaTahri.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.CarteFidelite;
import tn.esprit.spring.TPCafeAlaaTahri.services.ICarteFideliteService;

import java.util.List;

@RestController
@RequestMapping("/cartesfidelite")
public class CarteFideliteRestController {
    @Autowired
    private ICarteFideliteService carteFideliteService;

    @GetMapping
    public List<CarteFidelite> GETallCarteFidelite() {
        return carteFideliteService.selectAllCartesFidelite();
    }

    @PostMapping
    public CarteFidelite PostCarteFidelite(@RequestBody CarteFidelite carteFidelite) {
        return carteFideliteService.addCarteFidelite(carteFidelite);
    }

    @PostMapping("/addlist")
    public List<CarteFidelite> PutallCarteFidelite(@RequestBody List<CarteFidelite> cartesFidelite) {
        return carteFideliteService.saveCartesFidelite(cartesFidelite);
    }

    @GetMapping("/{id}")
    public CarteFidelite GetCarteFideliteById(@PathVariable long id) {
        return carteFideliteService.selectCarteFideliteById(id);
    }

    @GetMapping("/selectedId")
    public CarteFidelite GetSelectedCarteFideliteById(@RequestParam long id) {
        return carteFideliteService.selectCarteFideliteById(id);
    }

    @DeleteMapping("/{id}")
    public void DeleteCarteFideliteById(@PathVariable long id) {
        carteFideliteService.deleteCarteFideliteById(id);
    }

    @DeleteMapping("/all")
    public void DeleteAllCarteFidelite() {
        carteFideliteService.deleteAllCartesFidelite();
    }

    @DeleteMapping("/del")
    public void DeleteAllCarteFideliteById(@RequestBody CarteFidelite carteFidelite) {
        carteFideliteService.deleteCarteFidelite(carteFidelite);
    }

    @GetMapping("/count")
    public long GetAllCarteFideliteCount() {
        return carteFideliteService.countingCartesFidelite();
    }
}