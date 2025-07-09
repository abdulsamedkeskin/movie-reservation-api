package com.sametkeskin.movie_reservation_api.model;

import java.sql.Date;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "movies")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "movie_id", updatable = false, nullable = false)
    private UUID movieId;

    @Column(name = "movie_name", nullable = false, length = 50)
    private String movieName;

    @Column(name = "movie_description", nullable = false, length = 500)
    private String movieDescription;

    @Column(name = "movie_duration", nullable = false)
    private Duration movieDuration;

    @Column(name = "movie_release_date", nullable = false)
    private Date movieReleaseDate;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MovieImage> movieImages = new ArrayList<>();

}
