package com.sametkeskin.movie_reservation_api.dto.screen;

import java.util.List;

import lombok.Data;

@Data
public class ScreenRequest {
    private String screenName;
    private List<ScreenRow> screenRows;
}
