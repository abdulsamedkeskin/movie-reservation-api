package com.sametkeskin.movie_reservation_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sametkeskin.movie_reservation_api.dto.screen.ScreenDto;
import com.sametkeskin.movie_reservation_api.dto.screen.ScreenRequest;
import com.sametkeskin.movie_reservation_api.service.ScreenService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/theaters/{theaterId}/screens")
@RequiredArgsConstructor
public class ScreenController {
    private final ScreenService screenService;

    @GetMapping("")
    public ResponseEntity<List<ScreenDto>> getAllScreens(@PathVariable UUID theaterId) {
        List<ScreenDto> screens = screenService.getAllScreensByTheaterId(theaterId);
        return ResponseEntity.status(HttpStatus.OK).body(screens);
    }

    @GetMapping("/{screenId}")
    public ResponseEntity<ScreenDto> getScreenById(@PathVariable UUID theaterId, @PathVariable UUID screenId) {
        ScreenDto screen = screenService.getScreenById(theaterId, screenId);
        return ResponseEntity.status(HttpStatus.OK).body(screen);
    }

    @PostMapping("")
    public ResponseEntity<ScreenDto> createScreen(@PathVariable UUID theaterId,
            @RequestBody ScreenRequest screenRequest) {
        ScreenDto createdScreen = screenService.createScreen(theaterId, screenRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdScreen);
    }

    @PutMapping("/{screenId}")
    public ResponseEntity<ScreenDto> updateScreen(@PathVariable UUID theaterId, @PathVariable UUID screenId,
            @RequestBody ScreenRequest screenRequest) {
        ScreenDto updatedScreen = screenService.updateScreen(theaterId, screenId, screenRequest);
        return ResponseEntity.status(HttpStatus.OK).body(updatedScreen);
    }

    @DeleteMapping("/{screenId}")
    public ResponseEntity<Void> deleteScreen(@PathVariable UUID theaterId, @PathVariable UUID screenId) {
        screenService.deleteScreen(theaterId, screenId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
