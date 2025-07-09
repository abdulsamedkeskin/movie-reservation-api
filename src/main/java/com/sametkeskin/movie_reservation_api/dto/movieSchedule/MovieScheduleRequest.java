package com.sametkeskin.movie_reservation_api.dto.movieSchedule;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class MovieScheduleRequest {
    private UUID movieId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Timestamp movieScheduleStartTime;

    private BigDecimal movieSchedulePrice;
}
