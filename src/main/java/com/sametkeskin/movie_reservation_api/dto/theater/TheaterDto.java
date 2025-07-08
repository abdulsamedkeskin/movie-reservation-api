package com.sametkeskin.movie_reservation_api.dto.theater;

import java.util.List;
import java.util.UUID;

import com.sametkeskin.movie_reservation_api.dto.screen.ScreenDto;

import lombok.Data;

@Data
public class TheaterDto {
    private UUID theaterId;
    private String theaterName;
    private String theaterAddress;
    private String theaterCity;
    private Integer theaterNumberOfScreens;
    private List<ScreenDto> screens;
}
