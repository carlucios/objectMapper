package br.com.projeto.model;

import java.util.List;

public record Product(
        int id,
        String title,
        String description,
        String category,
        double price,
        double discountPercentage,
        double rating,
        int stock,
        List<String> tags,
        String brand,
        String sku,
        double weight,
        Dimensions dimensions,
        String warrantyInformation,
        String shippingInformation,
        String availabilityStatus,
        List<Review> reviews
) {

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
