package com.sametkeskin.movie_reservation_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sametkeskin.movie_reservation_api.dto.movie.MovieDto;
import com.sametkeskin.movie_reservation_api.dto.movie.MovieRequest;
import com.sametkeskin.movie_reservation_api.service.MovieService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping("")
    public ResponseEntity<List<MovieDto>> getAllMovies() {
        List<MovieDto> movies = movieService.getAllMovies();
        return ResponseEntity.status(200).body(movies);
    }

    @GetMapping("/{movieId}")
    public ResponseEntity<MovieDto> getMovieById(@PathVariable UUID movieId) {
        MovieDto movie = movieService.getMovieById(movieId);
        return ResponseEntity.status(200).body(movie);
    }

    @PostMapping("")
    public ResponseEntity<MovieDto> createMovie(@RequestBody MovieRequest movieRequest) {
        MovieDto createdMovie = movieService.createMovie(movieRequest);
        return ResponseEntity.status(Response.SC_CREATED).body(createdMovie);
    }

    @PutMapping("/{movieId}")
    public ResponseEntity<MovieDto> updateMovie(@PathVariable UUID movieId, @RequestBody MovieRequest movieRequest) {
        MovieDto updatedMovie = movieService.updateMovie(movieId, movieRequest);
        return ResponseEntity.status(Response.SC_OK).body(updatedMovie);
    }

    @DeleteMapping("/{movieId}")
    public ResponseEntity<Void> deleteMovie(@PathVariable UUID movieId) {
        movieService.deleteMovie(movieId);
        return ResponseEntity.status(Response.SC_NO_CONTENT).build();
    }

}
