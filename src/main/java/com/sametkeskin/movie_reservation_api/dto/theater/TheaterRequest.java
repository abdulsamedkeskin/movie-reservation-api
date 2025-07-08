package com.sametkeskin.movie_reservation_api.dto.theater;

import lombok.Data;

@Data
public class TheaterRequest {
    private String theaterName;
    private String theaterAddress;
    private String theaterCity;
}
