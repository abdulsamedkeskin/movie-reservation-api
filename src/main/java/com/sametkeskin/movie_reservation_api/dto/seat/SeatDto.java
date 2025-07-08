package com.sametkeskin.movie_reservation_api.dto.seat;

import java.util.UUID;

import lombok.Data;

@Data
public class SeatDto {
    private UUID seatId;
    private char seatRow;
    private Integer seatNumber;
    private boolean seatIsAvailable;
}
