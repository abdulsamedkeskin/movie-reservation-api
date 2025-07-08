package com.sametkeskin.movie_reservation_api.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.Formula;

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
@Table(name = "theaters")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Theater {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "theater_id", updatable = false, nullable = false)
    private UUID theaterId;

    @Column(name = "theater_name", nullable = false, length = 100)
    private String theaterName;

    @Column(name = "theater_address", nullable = false, length = 255)
    private String theaterAddress;

    @Column(name = "theater_city", nullable = false, length = 100)
    private String theaterCity;

    @Formula("(SELECT COUNT(s.screen_id) FROM screens s WHERE s.theater_id = theater_id)")
    private Integer theaterNumberOfScreens;

    @OneToMany(mappedBy = "theater", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Screen> screens = new ArrayList<>();

}