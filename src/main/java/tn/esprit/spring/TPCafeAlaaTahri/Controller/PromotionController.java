package tn.esprit.spring.TPCafeAlaaTahri.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Promotion;
import tn.esprit.spring.TPCafeAlaaTahri.services.IPromotionService;

import java.util.List;

@RestController
@RequestMapping("/promotions")
public class PromotionController {

    @Autowired
    private IPromotionService promotionService;

    @GetMapping
    public List<Promotion> getAllPromotions() {
        return promotionService.selectAllPromotions();
    }

    @GetMapping("/{id}")
    public Promotion getPromotionById(@PathVariable Long id) {
        return promotionService.selectPromotionById(id);
    }

    @PostMapping
    public Promotion createPromotion(@RequestBody Promotion promotion) {
        return promotionService.addPromotion(promotion);
    }

    @PutMapping("/{id}")
    public Promotion updatePromotion(@PathVariable Long id, @RequestBody Promotion promotion) {
        promotion.setIdPromotion(id);
        return promotionService.addPromotion(promotion);
    }

    @DeleteMapping("/{id}")
    public void deletePromotion(@PathVariable Long id) {
        promotionService.deletePromotionById(id);
    }
}