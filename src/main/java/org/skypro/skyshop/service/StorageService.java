package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;


    public StorageService() {
        this.products=new HashMap<>();
        this.articles=new HashMap<>();
        addTestData();
    }

    private void addTestData() {
        SimpleProduct apple = new SimpleProduct("яблоко", 50, UUID.randomUUID());
        products.put(apple.getId(), apple);

        SimpleProduct bread= new SimpleProduct("Хлеб",40,UUID.randomUUID());
        products.put(bread.getId(),bread);

        FixPriceProduct juice = new FixPriceProduct("Сок",UUID.randomUUID());
        products.put(juice.getId(),juice);

        DiscountedProduct cheese = new DiscountedProduct("Сыр",180,80,UUID.randomUUID());
        products.put(cheese.getId(),cheese);

        Article article = new Article("Курорты", "Море этим летом особенно теплое" +
                "...Холодный сок очень кстати , сок соку рознь ",UUID.randomUUID());
        articles.put(article.getId(),article);

        Article article2 = new Article("Комикс", "Человек паук против железного человека",UUID.randomUUID());
        articles.put(article2.getId(),article2);


    }

    public Collection<Product> getAllProducts(){
        return products.values();
    }

    public Collection<Article> getAllArticles(){
        return articles.values();
    }

    public Collection<Searchable> getAllSearchables() {
        Collection<Searchable> all = new ArrayList<>();
        all.addAll(products.values());
        all.addAll(articles.values());
        return all;
    }


}
