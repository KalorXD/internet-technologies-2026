package com.musiccatalogue.controller;

import com.musiccatalogue.dto.ArtistRequest;
import com.musiccatalogue.dto.ArtistResponse;
import com.musiccatalogue.service.ArtistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artists")
@RequiredArgsConstructor
public class ArtistController {

    private final ArtistService artistService;

    // GET /api/artists
    @GetMapping
    public List<ArtistResponse> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String genre) {

        if (search != null && !search.isBlank()) return artistService.search(search);
        if (genre  != null && !genre.isBlank())  return artistService.filterByGenre(genre);
        return artistService.findAll();
    }

    // GET /api/artists/genres
    @GetMapping("/genres")
    public List<String> getGenres() {
        return artistService.getAllGenres();
    }

    // GET /api/artists/{id}
    @GetMapping("/{id}")
    public ArtistResponse getById(@PathVariable Long id) {
        return artistService.findById(id);
    }

    // POST /api/artists
    @PostMapping
    public ResponseEntity<ArtistResponse> create(@Valid @RequestBody ArtistRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(artistService.create(req));
    }

    // PUT /api/artists/{id}
    @PutMapping("/{id}")
    public ArtistResponse update(@PathVariable Long id, @Valid @RequestBody ArtistRequest req) {
        return artistService.update(id, req);
    }

    // DELETE /api/artists/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        artistService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
