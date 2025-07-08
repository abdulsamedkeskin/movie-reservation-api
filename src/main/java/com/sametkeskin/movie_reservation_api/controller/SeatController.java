package com.sametkeskin.movie_reservation_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sametkeskin.movie_reservation_api.dto.seat.SeatDto;
import com.sametkeskin.movie_reservation_api.dto.seat.SeatRequest;
import com.sametkeskin.movie_reservation_api.service.SeatService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/theaters/{theaterId}/screens/{screenId}/seats")
@RequiredArgsConstructor
public class SeatController {
    private final SeatService seatService;

    @GetMapping("")
    public ResponseEntity<List<SeatDto>> getAllSeats(@PathVariable UUID theaterId, @PathVariable UUID screenId) {
        List<SeatDto> seats = seatService.getAllSeatsByScreenId(theaterId, screenId);
        return ResponseEntity.status(HttpStatus.OK).body(seats);
    }

    @GetMapping("/{seatId}")
    public ResponseEntity<SeatDto> getSeatById(@PathVariable UUID theaterId, @PathVariable UUID screenId,
            @PathVariable UUID seatId) {
        SeatDto seat = seatService.getSeatById(theaterId, screenId, seatId);
        return ResponseEntity.status(HttpStatus.OK).body(seat);
    }

    @PostMapping("")
    public ResponseEntity<SeatDto> createSeat(@PathVariable UUID theaterId, @PathVariable UUID screenId,
            @RequestBody SeatRequest seatRequest) {
        SeatDto createdSeat = seatService.createSeat(theaterId, screenId, seatRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdSeat);
    }

    @PutMapping("/{seatId}")
    public ResponseEntity<SeatDto> updateSeat(@PathVariable UUID theaterId, @PathVariable UUID screenId,
            @PathVariable UUID seatId, @RequestBody SeatRequest seatRequest) {
        SeatDto updatedSeat = seatService.updateSeat(theaterId, screenId, seatId, seatRequest);
        return ResponseEntity.status(HttpStatus.OK).body(updatedSeat);
    }

    @DeleteMapping("/{seatId}")
    public ResponseEntity<Void> deleteSeat(@PathVariable UUID seatId) {
        seatService.deleteSeat(seatId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
