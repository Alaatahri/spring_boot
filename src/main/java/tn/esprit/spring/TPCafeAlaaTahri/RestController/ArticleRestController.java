package tn.esprit.spring.TPCafeAlaaTahri.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Article;
import tn.esprit.spring.TPCafeAlaaTahri.services.IArticleService;

import java.util.List;

@RestController
@RequestMapping("/articles")
public class ArticleRestController {
    @Autowired
    private IArticleService articleService;

    @GetMapping
    public List<Article> GETallArticle() {
        return articleService.selectAllArticles();
    }

    @PostMapping
    public Article PostArticle(@RequestBody Article article) {
        return articleService.addArticle(article);
    }

    @PostMapping("/addlist")
    public List<Article> PutallArticle(@RequestBody List<Article> articles) {
        return articleService.saveArticles(articles);
    }

    @GetMapping("/{id}")
    public Article GetArticleById(@PathVariable long id) {
        return articleService.selectArticleById(id);
    }

    @GetMapping("/selectedId")
    public Article GetSelectedArticleById(@RequestParam long id) {
        return articleService.selectArticleById(id);
    }

    @DeleteMapping("/{id}")
    public void DeleteArticleById(@PathVariable long id) {
        articleService.deleteArticleById(id);
    }

    @DeleteMapping("/all")
    public void DeleteAllArticle() {
        articleService.deleteAllArticles();
    }

    @DeleteMapping("/del")
    public void DeleteAllArticleById(@RequestBody Article article) {
        articleService.deleteArticle(article);
    }

    @GetMapping("/count")
    public long GetAllArticleCount() {
        return articleService.countingArticles();
    }
}