package com.sametkeskin.movie_reservation_api.service;

import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.dto.movie.MovieDto;
import com.sametkeskin.movie_reservation_api.dto.movie.MovieRequest;
import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.model.Movie;
import com.sametkeskin.movie_reservation_api.model.MovieImage;
import com.sametkeskin.movie_reservation_api.repository.MovieRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class MovieService {

    private final ModelMapper modelMapper;

    private final MovieRepository movieRepository;

    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(movie -> modelMapper.map(movie, MovieDto.class))
                .toList();
    }

    public MovieDto getMovieById(UUID movieId) {
        Movie movie = movieRepository.findByMovieId(movieId)
                .orElseThrow(() -> new NotFoundException("Movie not found"));
        return modelMapper.map(movie, MovieDto.class);
    }

    public Movie getMovieByIdEntity(UUID movieId) {
        return movieRepository.findByMovieId(movieId)
                .orElseThrow(() -> new NotFoundException("Movie not found"));
    }

    public MovieDto createMovie(MovieRequest movieRequest) {
        Movie movie = modelMapper.map(movieRequest, Movie.class);
        if (movieRequest.getMovieImages() != null) {
            for (MovieImage image : movie.getMovieImages()) {
                image.setMovie(movie);
            }
        }
        Movie savedMovie = movieRepository.save(movie);
        return modelMapper.map(savedMovie, MovieDto.class);
    }

    public MovieDto updateMovie(UUID movieId, MovieRequest movieRequest) {
        Movie existingMovie = movieRepository.findByMovieId(movieId)
                .orElseThrow(() -> new NotFoundException("Movie not found"));
        modelMapper.map(movieRequest, existingMovie);
        Movie updatedMovie = movieRepository.save(existingMovie);
        return modelMapper.map(updatedMovie, MovieDto.class);
    }

    public void deleteMovie(UUID movieId) {
        Movie movie = movieRepository.findByMovieId(movieId)
                .orElseThrow(() -> new NotFoundException("Movie not found"));
        movieRepository.delete(movie);
    }

}
