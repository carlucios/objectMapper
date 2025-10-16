package br.com.projeto.controller;

import br.com.projeto.model.Product;
import br.com.projeto.service.GetProducts;

import java.util.List;
import java.util.Optional;

public class ProductController {

    private final GetProducts getProducts;

    public ProductController(GetProducts getProducts) {
        this.getProducts = getProducts;
    }

    public Optional<List<Product>> getProducts() {
        return getProducts.execute();
    }
}
