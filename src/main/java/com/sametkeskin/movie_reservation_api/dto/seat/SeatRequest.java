package com.sametkeskin.movie_reservation_api.dto.seat;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SeatRequest {
    private char seatRow;
    private Integer seatNumber;
    private boolean seatIsAvailable;
}
