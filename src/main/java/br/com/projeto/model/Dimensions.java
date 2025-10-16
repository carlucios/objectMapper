package br.com.projeto.model;

public record Dimensions(
        double width,
        double height,
        double depth
) {
    public String toString() {
        return  '\n' + "       {width: " + width + '\n' +
                "       height: " + height + '\n' +
                "       depth: " + depth + '}';
    }
}
