package com.musiccatalogue.controller;

import com.musiccatalogue.dto.AlbumRequest;
import com.musiccatalogue.dto.AlbumResponse;
import com.musiccatalogue.service.AlbumService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/albums")
@RequiredArgsConstructor
public class AlbumController {

    private final AlbumService albumService;

    // GET /api/albums
    @GetMapping
    public List<AlbumResponse> getAll(
            @RequestParam(required = false) Long artistId,
            @RequestParam(required = false) String search) {

        if (artistId != null)              return albumService.findByArtist(artistId);
        if (search != null && !search.isBlank()) return albumService.search(search);
        return albumService.findAll();
    }

    // GET /api/albums/{id}
    @GetMapping("/{id}")
    public AlbumResponse getById(@PathVariable Long id) {
        return albumService.findById(id);
    }

    // POST /api/albums
    @PostMapping
    public ResponseEntity<AlbumResponse> create(@Valid @RequestBody AlbumRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(albumService.create(req));
    }

    // PUT /api/albums/{id}
    @PutMapping("/{id}")
    public AlbumResponse update(@PathVariable Long id, @Valid @RequestBody AlbumRequest req) {
        return albumService.update(id, req);
    }

    // DELETE /api/albums/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        albumService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
