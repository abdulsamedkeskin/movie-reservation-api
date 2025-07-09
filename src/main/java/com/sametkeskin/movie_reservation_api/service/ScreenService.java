package com.sametkeskin.movie_reservation_api.service;

import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.dto.screen.ScreenDto;
import com.sametkeskin.movie_reservation_api.dto.screen.ScreenRequest;
import com.sametkeskin.movie_reservation_api.dto.seat.SeatRequest;
import com.sametkeskin.movie_reservation_api.exception.AlreadyExistsException;
import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.model.Screen;
import com.sametkeskin.movie_reservation_api.model.Theater;
import com.sametkeskin.movie_reservation_api.repository.ScreenRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class ScreenService {

    private final SeatService seatService;

    private final ModelMapper modelMapper;
    private final ScreenRepository screenRepository;
    private final TheaterService theaterService;

    public List<ScreenDto> getAllScreensByTheaterId(UUID theaterId) {
        Theater theater = theaterService.getTheaterByIdEntity(theaterId);
        List<Screen> screens = theater.getScreens();
        return screens.stream()
                .map(screen -> modelMapper.map(screen, ScreenDto.class))
                .toList();
    }

    public ScreenDto getScreenById(UUID theaterId, UUID screenId) {
        Screen screen = screenRepository.findByScreenId(screenId)
                .orElseThrow(() -> new NotFoundException("Screen not found"));
        if (screen.getTheater().getTheaterId().equals(theaterId) == false) {
            throw new NotFoundException("Screen not found in the specified theater");
        }
        return modelMapper.map(screen, ScreenDto.class);
    }

    public Screen getScreenByIdEntity(UUID theaterId, UUID screenId) {
        Screen screen = screenRepository.findByScreenId(screenId)
                .orElseThrow(() -> new NotFoundException("Screen not found"));
        if (screen.getTheater().getTheaterId().equals(theaterId) == false) {
            throw new NotFoundException("Screen not found in the specified theater");
        }
        return screen;
    }

    public ScreenDto createScreen(UUID theaterId, ScreenRequest screenRequest) {
        Theater theater = theaterService.getTheaterByIdEntity(theaterId);
        if (screenRepository.existsByScreenNameAndTheater(screenRequest.getScreenName(), theater)) {
            throw new AlreadyExistsException("Screen with the same name already exists in this theater");
        }
        Screen screen = modelMapper.map(screenRequest, Screen.class);
        screen.setTheater(theater);
        Screen savedScreen = screenRepository.save(screen);
        for (int i = 0; i < screenRequest.getScreenRows().size(); i++) {
            char rowChar = (char) ('A' + i);
            int seatCount = screenRequest.getScreenRows().get(i).getSeatCount();
            for (int j = 1; j <= seatCount; j++) {
                seatService.createSeat(theaterId, savedScreen.getScreenId(),
                        new SeatRequest(rowChar, j, true));
            }
        }
        return modelMapper.map(savedScreen, ScreenDto.class);
    }

    public ScreenDto updateScreen(UUID theaterId, UUID screenId, ScreenRequest screenRequest) {
        Screen existingScreen = screenRepository.findByScreenId(screenId)
                .orElseThrow(() -> new NotFoundException("Screen not found"));
        if (existingScreen.getTheater().getTheaterId().equals(theaterId) == false) {
            throw new NotFoundException("Screen not found in the specified theater");
        }
        if (screenRepository.existsByScreenNameAndTheater(screenRequest.getScreenName(), existingScreen.getTheater()) &&
                !existingScreen.getScreenName().equals(screenRequest.getScreenName())) {
            throw new AlreadyExistsException("Screen with the same name already exists in this theater");
        }

        modelMapper.map(screenRequest, existingScreen);
        Screen updatedScreen = screenRepository.save(existingScreen);
        return modelMapper.map(updatedScreen, ScreenDto.class);
    }

    public void deleteScreen(UUID theaterId, UUID screenId) {
        Screen screen = screenRepository.findByScreenId(screenId)
                .orElseThrow(() -> new NotFoundException("Screen not found"));
        if (screen.getTheater().getTheaterId().equals(theaterId) == false) {
            throw new NotFoundException("Screen not found in the specified theater");
        }
        screenRepository.delete(screen);
    }
}
