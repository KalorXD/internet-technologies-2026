package com.musiccatalogue.service;

import com.musiccatalogue.dto.*;
import com.musiccatalogue.exception.ResourceNotFoundException;
import com.musiccatalogue.model.Artist;
import com.musiccatalogue.repository.ArtistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ArtistService {

    private final ArtistRepository artistRepository;

    public List<ArtistResponse> findAll() {
        return artistRepository.findAll().stream().map(this::toResponse).toList();
    }

    public ArtistResponse findById(Long id) {
        return toResponse(getOrThrow(id));
    }

    public List<ArtistResponse> search(String name) {
        return artistRepository.findByNameContainingIgnoreCase(name)
                .stream().map(this::toResponse).toList();
    }

    public List<ArtistResponse> filterByGenre(String genre) {
        return artistRepository.findByGenreIgnoreCase(genre)
                .stream().map(this::toResponse).toList();
    }

    public List<String> getAllGenres() {
        return artistRepository.findAllGenres();
    }

    @Transactional
    public ArtistResponse create(ArtistRequest req) {
        Artist artist = Artist.builder()
                .name(req.getName())
                .genre(req.getGenre())
                .country(req.getCountry())
                .formedYear(req.getFormedYear())
                .bio(req.getBio())
                .build();
        return toResponse(artistRepository.save(artist));
    }

    @Transactional
    public ArtistResponse update(Long id, ArtistRequest req) {
        Artist artist = getOrThrow(id);
        artist.setName(req.getName());
        artist.setGenre(req.getGenre());
        artist.setCountry(req.getCountry());
        artist.setFormedYear(req.getFormedYear());
        artist.setBio(req.getBio());
        return toResponse(artistRepository.save(artist));
    }

    @Transactional
    public void delete(Long id) {
        artistRepository.delete(getOrThrow(id));
    }

    private Artist getOrThrow(Long id) {
        return artistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist", id));
    }

    private ArtistResponse toResponse(Artist a) {
        List<ArtistResponse.AlbumSummary> summaries = a.getAlbums().stream()
                .map(al -> ArtistResponse.AlbumSummary.builder()
                        .id(al.getId())
                        .title(al.getTitle())
                        .releaseYear(al.getReleaseYear())
                        .coverUrl(al.getCoverUrl())
                        .description(al.getDescription())
                        .build())
                .toList();

        return ArtistResponse.builder()
                .id(a.getId())
                .name(a.getName())
                .genre(a.getGenre())
                .country(a.getCountry())
                .formedYear(a.getFormedYear())
                .bio(a.getBio())
                .albumCount(summaries.size())
                .albums(summaries)
                .build();
    }
}
