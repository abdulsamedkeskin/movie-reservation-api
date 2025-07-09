package com.sametkeskin.movie_reservation_api.dto.movie;

import java.sql.Date;
import java.time.Duration;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class MovieRequest {
    private String movieName;
    private String movieDescription;

    @JsonFormat(pattern = "SECONDS")
    private Duration movieDuration;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date movieReleaseDate;

    private List<MovieImagesDto> movieImages;

}
