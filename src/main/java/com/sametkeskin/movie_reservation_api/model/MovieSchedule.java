package com.sametkeskin.movie_reservation_api.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "movie_schedules")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "movie_schedule_id", nullable = false, unique = true)
    private UUID movieScheduleId;

    @Column(name = "movie_schedule_start_time", nullable = false)
    private Timestamp movieScheduleStartTime;

    @Column(name = "movie_schedule_end_time", nullable = false)
    private Timestamp movieScheduleEndTime;

    @Column(name = "movie_schedule_price", nullable = false)
    private BigDecimal movieSchedulePrice;

    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    @ManyToOne
    @JoinColumn(name = "screen_id", nullable = false)
    private Screen screen;

    @OneToMany(mappedBy = "movieSchedule")
    private List<Ticket> tickets = new ArrayList<>();

}
