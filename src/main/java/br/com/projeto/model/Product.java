package br.com.projeto.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @JsonProperty
    private int id;
    @JsonProperty
    private String title;
    @JsonProperty
    private String description;
    @JsonProperty
    private String category;
    @JsonProperty
    private double price;
    @JsonProperty
    private double discountPercentage;
    @JsonProperty
    private double rating;
    @JsonProperty
    private int stock;
    @JsonProperty
    private List<String> tags;
    @JsonProperty
    private String brand;
    @JsonProperty
    private String sku;
    @JsonProperty
    private double weight;
    @JsonProperty
    private Dimensions dimensions;
    @JsonProperty
    private String warrantyInformation;
    @JsonProperty
    private String shippingInformation;
    @JsonProperty
    private String availabilityStatus;
    @JsonProperty
    private List<Review> reviews;

    @Override
    public String toString() {
        return "Product: " + '\n' +
                " id: " + id + '\n' +
                " title: " + title + '\n' +
                " description: " + description + '\n' +
                " category: " + category + '\n' +
                " price: " + price + '\n' +
                " discountPercentage: " + discountPercentage + '\n' +
                " rating: " + rating + '\n' +
                " stock: " + stock + '\n' +
                " tags: " + tags + '\n' +
                " brand: " + brand + '\n' +
                " sku: " + sku + '\n' +
                " weight: " + weight + '\n' +
                " dimensions: " + dimensions + '\n' +
                " warrantyInformation: " + warrantyInformation + '\n' +
                " shippingInformation: " + shippingInformation + '\n' +
                " availabilityStatus: " + availabilityStatus + '\n' +
                " reviews: " + reviews + '\n';
    }
}

