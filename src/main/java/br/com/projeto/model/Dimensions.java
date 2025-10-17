package br.com.projeto.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Dimensions {

    @JsonProperty
    private double width;
    @JsonProperty
    private double height;
    @JsonProperty
    private double depth;

    @Override
    public String toString() {
        return '\n' +
                "       {width: " + width + '\n' +
                "       height: " + height + '\n' +
                "       depth: " + depth + '}';
    }
}
