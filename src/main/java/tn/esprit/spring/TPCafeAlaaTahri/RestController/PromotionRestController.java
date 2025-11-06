package tn.esprit.spring.TPCafeAlaaTahri.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Promotion;
import tn.esprit.spring.TPCafeAlaaTahri.services.IPromotionService;

import java.util.List;

@RestController
@RequestMapping("/promotions")
public class PromotionRestController {
    @Autowired
    private IPromotionService promotionService;

    @GetMapping
    public List<Promotion> GETallPromotion() {
        return promotionService.selectAllPromotions();
    }

    @PostMapping
    public Promotion PostPromotion(@RequestBody Promotion promotion) {
        return promotionService.addPromotion(promotion);
    }

    @PostMapping("/addlist")
    public List<Promotion> PutallPromotion(@RequestBody List<Promotion> promotions) {
        return promotionService.savePromotions(promotions);
    }

    @GetMapping("/{id}")
    public Promotion GetPromotionById(@PathVariable long id) {
        return promotionService.selectPromotionById(id);
    }

    @GetMapping("/selectedId")
    public Promotion GetSelectedPromotionById(@RequestParam long id) {
        return promotionService.selectPromotionById(id);
    }

    @DeleteMapping("/{id}")
    public void DeletePromotionById(@PathVariable long id) {
        promotionService.deletePromotionById(id);
    }

    @DeleteMapping("/all")
    public void DeleteAllPromotion() {
        promotionService.deleteAllPromotions();
    }

    @DeleteMapping("/del")
    public void DeleteAllPromotionById(@RequestBody Promotion promotion) {
        promotionService.deletePromotion(promotion);
    }

    @GetMapping("/count")
    public long GetAllPromotionCount() {
        return promotionService.countingPromotions();
    }
}