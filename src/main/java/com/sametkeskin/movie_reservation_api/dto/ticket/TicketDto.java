package com.sametkeskin.movie_reservation_api.dto.ticket;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.UUID;

import com.sametkeskin.movie_reservation_api.dto.movieSchedule.MovieScheduleDto;
import com.sametkeskin.movie_reservation_api.dto.seat.SeatDto;
import com.sametkeskin.movie_reservation_api.dto.user.UserDto;

import lombok.Data;

@Data
public class TicketDto {
    private UUID ticketId;
    private String ticketCode;
    private Timestamp ticketCreationTime;
    private BigDecimal ticketPricePaid;
    private UserDto user;
    private SeatDto seat;
    private MovieScheduleDto movieSchedule;

}
