package com.Timir.springdatajpatutorial.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@AttributeOverrides({
        @AttributeOverride(
                name = "genre",
                column = @Column(name = "me_genre")
        ),
        @AttributeOverride(
                name = "available",
                column = @Column(name = "me_available")
        ),
        @AttributeOverride(
                name = "description",
                column = @Column(name = "me_description")
        )
})

public class MovieExtension {
    private String genre; //name
    private Boolean available; //email
    private String description; //mobile
}
