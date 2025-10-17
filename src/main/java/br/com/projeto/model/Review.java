package br.com.projeto.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class Review {
    @JsonProperty
    private int rating;
    @JsonProperty
    private String comment;
    @JsonProperty
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSX")
    private OffsetDateTime date;
    @JsonProperty
    private String reviewerName;
    @JsonProperty
    private String reviewerEmail;

    @Override
    public String toString() {
        return '\n' +
                "       {rating: " + rating + '\n' +
                "       comment: " + comment + '\n' +
                "       date: " + date + '\n' +
                "       reviewer name: " + reviewerName + '\n' +
                "       reviewer email: " + reviewerEmail + '}';
    }
}

