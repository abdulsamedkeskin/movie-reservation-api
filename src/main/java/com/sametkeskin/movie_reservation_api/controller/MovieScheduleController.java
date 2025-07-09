package com.sametkeskin.movie_reservation_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sametkeskin.movie_reservation_api.dto.movieSchedule.MovieScheduleDto;
import com.sametkeskin.movie_reservation_api.dto.movieSchedule.MovieScheduleRequest;
import com.sametkeskin.movie_reservation_api.service.MovieScheduleService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/theaters/{theaterId}/screens/{screenId}/movie-schedules")
@RequiredArgsConstructor
public class MovieScheduleController {
    private final MovieScheduleService movieScheduleService;

    @GetMapping("")
    public ResponseEntity<List<MovieScheduleDto>> getAllMovieSchedules(@PathVariable UUID screenId) {
        List<MovieScheduleDto> movieSchedules = movieScheduleService.getAllMovieSchedulesByScreenId(screenId);
        return ResponseEntity.status(HttpStatus.OK).body(movieSchedules);
    }

    @GetMapping("/{movieScheduleId}")
    public ResponseEntity<MovieScheduleDto> getMovieScheduleById(@PathVariable UUID movieScheduleId) {
        MovieScheduleDto movieSchedule = movieScheduleService.getMovieScheduleById(movieScheduleId);
        return ResponseEntity.status(HttpStatus.OK).body(movieSchedule);
    }

    @PostMapping("")
    public ResponseEntity<MovieScheduleDto> createMovieSchedule(@PathVariable UUID screenId,
            @RequestBody MovieScheduleRequest movieScheduleRequest) {
        MovieScheduleDto createdMovieSchedule = movieScheduleService.createMovieSchedule(screenId,
                movieScheduleRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMovieSchedule);
    }

    @PutMapping("/{movieScheduleId}")
    public ResponseEntity<MovieScheduleDto> updateMovieSchedule(@PathVariable UUID screenId,
            @PathVariable UUID movieScheduleId,
            @RequestBody MovieScheduleRequest movieScheduleRequest) {
        MovieScheduleDto updatedMovieSchedule = movieScheduleService.updateMovieSchedule(screenId, movieScheduleId,
                movieScheduleRequest);
        return ResponseEntity.status(HttpStatus.OK).body(updatedMovieSchedule);
    }

    @DeleteMapping("/{movieScheduleId}")
    public ResponseEntity<Void> deleteMovieSchedule(@PathVariable UUID movieScheduleId) {
        movieScheduleService.deleteMovieSchedule(movieScheduleId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
