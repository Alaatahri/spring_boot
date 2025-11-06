package tn.esprit.spring.TPCafeAlaaTahri.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Article;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService implements IArticleService {

    @Autowired
    private tn.esprit.spring.TPCafeAlaaTahri.repositories.IArticleRepository IArticleRepository;

    @Override
    public Article addArticle(Article a) {
        return IArticleRepository.save(a);
    }

    @Override
    public List<Article> saveArticles(List<Article> articles) {
        return IArticleRepository.saveAll(articles);
    }

    @Override
    public Article selectArticleById(long id) {
        Optional<Article> optionalArticle = IArticleRepository.findById(id);
        return optionalArticle.orElse(null);
    }

    @Override
    public List<Article> selectAllArticles() {
        return IArticleRepository.findAll();
    }

    @Override
    public void deleteArticle(Article a) {
        IArticleRepository.delete(a);
    }

    @Override
    public void deleteAllArticles() {
        IArticleRepository.deleteAll();
    }

    @Override
    public void deleteArticleById(long id) {
        IArticleRepository.deleteById(id);
    }

    @Override
    public long countingArticles() {
        return IArticleRepository.count();
    }

    @Override
    public boolean verifArticleById(long id) {
        return IArticleRepository.existsById(id);
    }
}