package com.musiccatalogue.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artist")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Artist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Genre is required")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String genre;

    @NotBlank(message = "Country is required")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String country;

    @Min(value = 1800, message = "Formed year seems too far in the past")
    @Max(value = 2100, message = "Formed year seems too far in the future")
    @Column(name = "formed_year")
    private Integer formedYear;

    @Size(max = 1000)
    @Column(length = 1000)
    private String bio;

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @Builder.Default
    private List<Album> albums = new ArrayList<>();
}
