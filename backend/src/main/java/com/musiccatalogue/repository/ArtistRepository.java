package com.musiccatalogue.repository;

import com.musiccatalogue.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArtistRepository extends JpaRepository<Artist, Long> {

    @Query("SELECT a FROM Artist a LEFT JOIN FETCH a.albums WHERE a.id = :id")
    Optional<Artist> findByIdWithAlbums(Long id);

    List<Artist> findByNameContainingIgnoreCase(String name);

    List<Artist> findByGenreIgnoreCase(String genre);

    @Query("SELECT DISTINCT a.genre FROM Artist a ORDER BY a.genre")
    List<String> findAllGenres();
}
