package com.sametkeskin.movie_reservation_api.dto.screen;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.UUID;

import com.sametkeskin.movie_reservation_api.dto.movie.MovieDto;

import lombok.Data;

@Data
public class ScreenMovieScheduleDto {
    private UUID movieScheduleId;
    private Timestamp movieScheduleStartTime;
    private Timestamp movieScheduleEndTime;
    private BigDecimal movieSchedulePrice;
    private MovieDto movie;
}
