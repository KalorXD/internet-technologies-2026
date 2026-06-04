package com.musiccatalogue.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ArtistRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 150)
    private String name;

    @NotBlank(message = "Genre is required")
    @Size(max = 100)
    private String genre;

    @NotBlank(message = "Country is required")
    @Size(max = 100)
    private String country;

    @Min(1800) @Max(2100)
    private Integer formedYear;

    @Size(max = 1000)
    private String bio;
}
