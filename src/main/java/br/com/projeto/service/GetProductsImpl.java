package br.com.projeto.service;

import br.com.projeto.model.Product;

import java.util.List;
import java.util.Optional;

public interface getProducts {

    public Optional<List<Product>> execute();
}
