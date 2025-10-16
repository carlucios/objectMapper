package br.com.projeto;

import br.com.projeto.controller.ProductController;
import br.com.projeto.model.Product;
import br.com.projeto.service.GetProducts;
import br.com.projeto.service.GetProductsImpl;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GetProducts service = new GetProductsImpl();
        ProductController controller = new ProductController(service);

        List<Product> products = controller.getProducts().get();
        products.forEach(System.out::println);
    }
}