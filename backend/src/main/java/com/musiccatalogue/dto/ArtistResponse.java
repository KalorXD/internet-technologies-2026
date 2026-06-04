package com.musiccatalogue.dto;

import lombok.*;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ArtistResponse {
    private Long id;
    private String name;
    private String genre;
    private String country;
    private Integer formedYear;
    private String bio;
    private int albumCount;
    private List<AlbumSummary> albums;

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class AlbumSummary {
        private Long id;
        private String title;
        private Integer releaseYear;
        private String coverUrl;
        private String description;
    }
}
