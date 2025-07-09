package com.sametkeskin.movie_reservation_api.service;

import java.util.List;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.dto.seat.SeatDto;
import com.sametkeskin.movie_reservation_api.dto.seat.SeatRequest;
import com.sametkeskin.movie_reservation_api.exception.AlreadyExistsException;
import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.model.Screen;
import com.sametkeskin.movie_reservation_api.model.Seat;
import com.sametkeskin.movie_reservation_api.repository.ScreenRepository;
import com.sametkeskin.movie_reservation_api.repository.SeatRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;
    private final ModelMapper modelMapper;

    public List<SeatDto> getAllSeatsByScreenId(UUID theaterId, UUID screenId) {
        Screen screen = screenRepository.findByScreenId(screenId)
                .orElseThrow(() -> new NotFoundException("Screen not found"));
        List<Seat> seats = screen.getSeats();
        return seats.stream()
                .map(seat -> modelMapper.map(seat, SeatDto.class))
                .toList();
    }

    public SeatDto getSeatById(UUID theaterId, UUID screenId, UUID seatId) {
        Seat seat = seatRepository.findBySeatId(seatId)
                .orElseThrow(() -> new NotFoundException("Seat not found"));
        if (seat.getScreen().getTheater().getTheaterId().equals(theaterId) == false ||
                seat.getScreen().getScreenId().equals(screenId) == false) {
            throw new NotFoundException("Seat not found in the specified theater and screen");
        }
        return modelMapper.map(seat, SeatDto.class);
    }

    public Seat getSeatByIdEntity(UUID seatId) {
        return seatRepository.findBySeatId(seatId)
                .orElseThrow(() -> new NotFoundException("Seat not found"));
    }

    public SeatDto createSeat(UUID theaterId, UUID screenId, SeatRequest seatRequest) {
        Screen screen = screenRepository.findByScreenId(screenId)
                .orElseThrow(() -> new NotFoundException("Screen not found"));
        Seat seat = modelMapper.map(seatRequest, Seat.class);
        seat.setScreen(screen);
        Seat savedSeat = seatRepository.save(seat);
        return modelMapper.map(savedSeat, SeatDto.class);
    }

    public SeatDto updateSeat(UUID theaterId, UUID screenId, UUID seatId, SeatRequest seatRequest) {
        Seat existingSeat = seatRepository.findBySeatId(seatId)
                .orElseThrow(() -> new NotFoundException("Seat not found"));
        if (existingSeat.getScreen().getTheater().getTheaterId().equals(theaterId) == false ||
                existingSeat.getScreen().getScreenId().equals(screenId) == false) {
            throw new NotFoundException("Seat not found in the specified theater and screen");
        }
        if (seatRepository.existsBySeatRowAndSeatNumberAndScreen(
                seatRequest.getSeatRow(), seatRequest.getSeatNumber(), existingSeat.getScreen())) {
            throw new AlreadyExistsException("Seat already exists in this screen");
        }
        modelMapper.map(seatRequest, existingSeat);
        Seat updatedSeat = seatRepository.save(existingSeat);
        return modelMapper.map(updatedSeat, SeatDto.class);
    }

    public void updateSeatStatus(UUID seatId, boolean isAvailable) {
        Seat seat = seatRepository.findBySeatId(seatId)
                .orElseThrow(() -> new NotFoundException("Seat not found"));
        seat.setSeatIsAvailable(isAvailable);
        seatRepository.save(seat);
    }

    public void deleteSeat(UUID seatId) {
        Seat seat = seatRepository.findBySeatId(seatId)
                .orElseThrow(() -> new NotFoundException("Seat not found"));
        seatRepository.delete(seat);
    }

}
