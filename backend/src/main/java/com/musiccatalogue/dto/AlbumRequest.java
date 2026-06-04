package com.musiccatalogue.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AlbumRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 200)
    private String title;

    @Min(1800) @Max(2100)
    private Integer releaseYear;

    @Size(max = 500)
    private String coverUrl;

    @Size(max = 1000)
    private String description;

    @NotNull(message = "Artist ID is required")
    private Long artistId;
}
