package com.sametkeskin.movie_reservation_api.dto.ticket;

import java.util.UUID;

import lombok.Data;

@Data
public class TicketRequest {
    private UUID seatId;
}
