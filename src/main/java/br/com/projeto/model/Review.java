package br.com.projeto.model;

import java.time.OffsetDateTime;

public record Review(
        int rating,
        String comment,
        OffsetDateTime date,
        String reviewerName,
        String reviewerEmail
)  {

    public String toString() {
        return  '\n' + "       {rating: " + rating + '\n' +
                "       comment: " + comment + '\n' +
                "       date: " + date + '\n' +
                "       reviewer name: " + reviewerName + '\n' +
                "       reviewer email: " + reviewerEmail + '}';
    }
}
