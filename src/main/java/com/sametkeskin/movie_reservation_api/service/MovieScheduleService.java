package com.sametkeskin.movie_reservation_api.service;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.dto.movieSchedule.MovieScheduleDto;
import com.sametkeskin.movie_reservation_api.dto.movieSchedule.MovieScheduleRequest;
import com.sametkeskin.movie_reservation_api.exception.ConflictException;
import com.sametkeskin.movie_reservation_api.exception.LogicException;
import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.exception.NotNullException;
import com.sametkeskin.movie_reservation_api.model.Movie;
import com.sametkeskin.movie_reservation_api.model.MovieSchedule;
import com.sametkeskin.movie_reservation_api.model.Screen;
import com.sametkeskin.movie_reservation_api.repository.MovieScheduleRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class MovieScheduleService {
    private final ModelMapper modelMapper;
    private final MovieScheduleRepository movieScheduleRepository;
    private final ScreenService screenService;
    private final MovieService movieService;

    public List<MovieScheduleDto> getAllMovieSchedulesByScreenId(UUID screenId) {
        Screen screen = screenService.getScreenByIdEntity(screenId);
        List<MovieSchedule> movieSchedules = screen.getMovieSchedules();
        return movieSchedules.stream()
                .map(movieSchedule -> modelMapper.map(movieSchedule, MovieScheduleDto.class))
                .toList();
    }

    public MovieScheduleDto getMovieScheduleById(UUID movieScheduleId) {
        MovieSchedule movieSchedule = movieScheduleRepository.findByMovieScheduleId(movieScheduleId).orElseThrow(
                () -> new NotFoundException("Movie schedule not found"));
        return modelMapper.map(movieSchedule, MovieScheduleDto.class);
    }

    public MovieSchedule getMovieScheduleByIdEntity(UUID movieScheduleId) {
        return movieScheduleRepository.findByMovieScheduleId(movieScheduleId)
                .orElseThrow(() -> new NotFoundException("Movie schedule not found"));
    }

    private boolean movieScheduleTimeConflict(MovieSchedule newSchedule, List<MovieSchedule> existingSchedules) {
        for (MovieSchedule existingSchedule : existingSchedules) {
            if (existingSchedule.getMovieScheduleStartTime().before(newSchedule.getMovieScheduleEndTime())
                    && newSchedule.getMovieScheduleStartTime().before(existingSchedule.getMovieScheduleEndTime())) {
                return true;
            }
        }
        return false;
    }

    public MovieScheduleDto createMovieSchedule(UUID screenId, MovieScheduleRequest movieScheduleRequest) {
        if (movieScheduleRequest.getMovieSchedulePrice() == null) {
            throw new NotNullException("Movie schedule price cannot be null");
        }

        if (movieScheduleRequest.getMovieScheduleStartTime() == null) {
            throw new NotNullException("Movie schedule start time cannot be null");
        }
        if (movieScheduleRequest.getMovieScheduleStartTime().before(new Timestamp(System.currentTimeMillis()))) {
            throw new LogicException("Movie schedule start time cannot be in the past");
        }

        Movie movie = movieService.getMovieByIdEntity(movieScheduleRequest.getMovieId());
        Screen screen = screenService.getScreenByIdEntity(screenId);
        MovieSchedule movieSchedule = new MovieSchedule();

        movieSchedule.setMovieScheduleStartTime(movieScheduleRequest.getMovieScheduleStartTime());

        movieSchedule.setMovieScheduleEndTime(
                Timestamp.from(movieSchedule.getMovieScheduleStartTime().toInstant().plus(movie.getMovieDuration())));
        movieSchedule.setMovieSchedulePrice(movieScheduleRequest.getMovieSchedulePrice());
        List<MovieSchedule> existingSchedules = screen.getMovieSchedules();
        if (movieScheduleTimeConflict(movieSchedule, existingSchedules)) {
            throw new ConflictException("Movie schedule time conflicts with existing schedules");
        }
        movieSchedule.setMovie(movie);
        movieSchedule.setScreen(screen);
        MovieSchedule savedMovieSchedule = movieScheduleRepository.save(movieSchedule);
        return modelMapper.map(savedMovieSchedule, MovieScheduleDto.class);
    }

    public MovieScheduleDto updateMovieSchedule(UUID screenId, UUID movieScheduleId,
            MovieScheduleRequest movieScheduleRequest) {
        Screen screen = screenService.getScreenByIdEntity(screenId);

        MovieSchedule existingMovieSchedule = movieScheduleRepository.findByMovieScheduleId(movieScheduleId)
                .orElseThrow(() -> new NotFoundException("Movie schedule not found"));
        List<MovieSchedule> existingSchedules = screen.getMovieSchedules();
        if (movieScheduleTimeConflict(existingMovieSchedule, existingSchedules) && !existingMovieSchedule
                .getMovieScheduleId().equals(movieScheduleId)) {
            throw new IllegalArgumentException("Movie schedule time conflicts with existing schedules");
        }

        if (existingMovieSchedule.getMovieScheduleStartTime().before(new Timestamp(System.currentTimeMillis()))) {
            throw new IllegalArgumentException("Movie schedule start time cannot be in the past");
        }
        modelMapper.map(movieScheduleRequest, existingMovieSchedule);
        MovieSchedule updatedMovieSchedule = movieScheduleRepository.save(existingMovieSchedule);
        return modelMapper.map(updatedMovieSchedule, MovieScheduleDto.class);
    }

    public void deleteMovieSchedule(UUID movieScheduleId) {
        MovieSchedule movieSchedule = movieScheduleRepository.findByMovieScheduleId(movieScheduleId)
                .orElseThrow(() -> new NotFoundException("Movie schedule not found"));
        movieScheduleRepository.delete(movieSchedule);
    }

}