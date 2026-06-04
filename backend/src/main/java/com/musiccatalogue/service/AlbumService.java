package com.musiccatalogue.service;

import com.musiccatalogue.dto.AlbumRequest;
import com.musiccatalogue.dto.AlbumResponse;
import com.musiccatalogue.exception.ResourceNotFoundException;
import com.musiccatalogue.model.Album;
import com.musiccatalogue.model.Artist;
import com.musiccatalogue.repository.AlbumRepository;
import com.musiccatalogue.repository.ArtistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final ArtistRepository artistRepository;

    public List<AlbumResponse> findAll() {
        return albumRepository.findAll().stream().map(this::toResponse).toList();
    }

    public AlbumResponse findById(Long id) {
        return toResponse(getOrThrow(id));
    }

    public List<AlbumResponse> findByArtist(Long artistId) {
        return albumRepository.findByArtistId(artistId).stream().map(this::toResponse).toList();
    }

    public List<AlbumResponse> search(String title) {
        return albumRepository.findByTitleContainingIgnoreCase(title)
                .stream().map(this::toResponse).toList();
    }

    @Transactional
    public AlbumResponse create(AlbumRequest req) {
        Artist artist = artistRepository.findById(req.getArtistId())
                .orElseThrow(() -> new ResourceNotFoundException("Artist", req.getArtistId()));

        Album album = Album.builder()
                .title(req.getTitle())
                .releaseYear(req.getReleaseYear())
                .coverUrl(req.getCoverUrl())
                .description(req.getDescription())
                .artist(artist)
                .build();
        return toResponse(albumRepository.save(album));
    }

    @Transactional
    public AlbumResponse update(Long id, AlbumRequest req) {
        Album album = getOrThrow(id);
        Artist artist = artistRepository.findById(req.getArtistId())
                .orElseThrow(() -> new ResourceNotFoundException("Artist", req.getArtistId()));

        album.setTitle(req.getTitle());
        album.setReleaseYear(req.getReleaseYear());
        album.setCoverUrl(req.getCoverUrl());
        album.setDescription(req.getDescription());
        album.setArtist(artist);
        return toResponse(albumRepository.save(album));
    }

    @Transactional
    public void delete(Long id) {
        albumRepository.delete(getOrThrow(id));
    }

    private Album getOrThrow(Long id) {
        return albumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Album", id));
    }

    private AlbumResponse toResponse(Album al) {
        return AlbumResponse.builder()
                .id(al.getId())
                .title(al.getTitle())
                .releaseYear(al.getReleaseYear())
                .coverUrl(al.getCoverUrl())
                .description(al.getDescription())
                .artistId(al.getArtist().getId())
                .artistName(al.getArtist().getName())
                .build();
    }
}
