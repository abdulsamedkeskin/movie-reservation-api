package com.sametkeskin.movie_reservation_api.dto.screen;

import lombok.Data;

@Data
public class ScreenRequest {
    private String screenName;
    private Integer screenRowCount;
    private Integer screenColumnCount;
}
