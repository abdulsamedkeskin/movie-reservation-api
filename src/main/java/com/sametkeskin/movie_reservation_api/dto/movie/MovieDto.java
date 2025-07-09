package com.sametkeskin.movie_reservation_api.dto.movie;

import java.sql.Date;
import java.time.Duration;
import java.util.List;
import java.util.UUID;

import lombok.Data;

@Data
public class MovieDto {
    private UUID movieId;
    private String movieName;
    private String movieDescription;
    private Duration movieDuration;
    private Date movieReleaseDate;
    private List<MovieImagesDto> movieImages;

}
