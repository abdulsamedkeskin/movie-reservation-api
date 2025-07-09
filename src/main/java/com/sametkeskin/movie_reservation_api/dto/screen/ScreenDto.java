package com.sametkeskin.movie_reservation_api.dto.screen;

import java.util.List;
import java.util.UUID;

import com.sametkeskin.movie_reservation_api.dto.seat.SeatDto;

import lombok.Data;

@Data
public class ScreenDto {
    private UUID screenId;
    private String screenName;
    private Integer screenCapacity;
    private List<SeatDto> seats;
    private List<ScreenMovieScheduleDto> movieSchedules;
}
