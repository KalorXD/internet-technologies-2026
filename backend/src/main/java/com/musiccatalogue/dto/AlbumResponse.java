package com.musiccatalogue.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AlbumResponse {
    private Long id;
    private String title;
    private Integer releaseYear;
    private String coverUrl;
    private String description;
    private Long artistId;
    private String artistName;
}
