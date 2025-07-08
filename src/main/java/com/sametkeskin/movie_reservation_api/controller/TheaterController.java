package com.sametkeskin.movie_reservation_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sametkeskin.movie_reservation_api.dto.theater.TheaterDto;
import com.sametkeskin.movie_reservation_api.dto.theater.TheaterRequest;
import com.sametkeskin.movie_reservation_api.service.TheaterService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/theaters")
@RequiredArgsConstructor
public class TheaterController {

    private final TheaterService theaterService;

    @GetMapping("")
    public ResponseEntity<List<TheaterDto>> getAllTheaters() {
        List<TheaterDto> theaters = theaterService.getAllTheaters();
        return ResponseEntity.status(HttpStatus.OK).body(theaters);
    }

    @GetMapping("/{theaterId}")
    public ResponseEntity<TheaterDto> getTheaterById(@PathVariable UUID theaterId) {
        TheaterDto theater = theaterService.getTheaterById(theaterId);
        return ResponseEntity.status(HttpStatus.OK).body(theater);
    }

    @PostMapping("")
    public ResponseEntity<TheaterDto> createTheater(@RequestBody TheaterRequest theaterRequest) {
        TheaterDto createdTheater = theaterService.createTheater(theaterRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTheater);

    }

    @PutMapping("/{theaterId}")
    public ResponseEntity<TheaterDto> updateTheater(@PathVariable UUID theaterId,
            @RequestBody TheaterRequest theaterRequest) {
        TheaterDto updatedTheater = theaterService.updateTheater(theaterId, theaterRequest);

        return ResponseEntity.status(HttpStatus.OK).body(updatedTheater);
    }

    @DeleteMapping("/{theaterId}")
    public ResponseEntity<Void> deleteTheater(@PathVariable UUID theaterId) {
        theaterService.deleteTheater(theaterId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
