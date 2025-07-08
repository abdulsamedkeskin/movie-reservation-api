package com.sametkeskin.movie_reservation_api.service;

import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.dto.theater.TheaterDto;
import com.sametkeskin.movie_reservation_api.dto.theater.TheaterRequest;
import com.sametkeskin.movie_reservation_api.exception.AlreadyExistsException;
import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.model.Theater;
import com.sametkeskin.movie_reservation_api.repository.TheaterRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class TheaterService {

    private final ModelMapper modelMapper;
    private final TheaterRepository theaterRepository;

    public List<TheaterDto> getAllTheaters() {
        List<Theater> theaters = theaterRepository.findAll();
        return theaters.stream().map(theater -> modelMapper.map(theater, TheaterDto.class)).toList();
    }

    public TheaterDto createTheater(TheaterRequest theaterRequest) {
        if (theaterRepository.findByTheaterAddress(theaterRequest.getTheaterAddress()).isPresent()
                && theaterRepository.findByTheaterCity(theaterRequest.getTheaterCity()).isPresent()) {
            throw new AlreadyExistsException("Theater with the same address and city already exists.");
        }
        Theater theater = modelMapper.map(theaterRequest, Theater.class);
        Theater savedTheater = theaterRepository.save(theater);
        return modelMapper.map(savedTheater, TheaterDto.class);
    }

    public TheaterDto getTheaterById(UUID theaterId) {
        Theater theater = theaterRepository.findByTheaterId(theaterId)
                .orElseThrow(() -> new NotFoundException("Theater not found"));
        return modelMapper.map(theater, TheaterDto.class);
    }

    public Theater getTheaterByIdEntity(UUID theaterId) {
        return theaterRepository.findByTheaterId(theaterId)
                .orElseThrow(() -> new NotFoundException("Theater not found"));
    }

    public boolean existsByTheaterId(UUID theaterId) {
        return theaterRepository.existsByTheaterId(theaterId);
    }

    public TheaterDto updateTheater(UUID theaterId, TheaterRequest theaterRequest) {
        Theater existingTheater = theaterRepository.findByTheaterId(theaterId)
                .orElseThrow(() -> new NotFoundException("Theater not found"));

        if (theaterRepository.findByTheaterAddress(theaterRequest.getTheaterAddress()).isPresent()
                && theaterRepository.findByTheaterCity(theaterRequest.getTheaterCity()).isPresent()) {
            throw new AlreadyExistsException("Theater with the same address and city already exists.");
        }

        modelMapper.map(theaterRequest, existingTheater);
        Theater updatedTheater = theaterRepository.save(existingTheater);
        return modelMapper.map(updatedTheater, TheaterDto.class);
    }

    public void deleteTheater(UUID theaterId) {
        Theater theater = theaterRepository.findByTheaterId(theaterId)
                .orElseThrow(() -> new NotFoundException("Theater not found"));
        theaterRepository.delete(theater);
    }

}
