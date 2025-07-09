package com.sametkeskin.movie_reservation_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sametkeskin.movie_reservation_api.dto.ticket.TicketDto;
import com.sametkeskin.movie_reservation_api.dto.ticket.TicketRequest;
import com.sametkeskin.movie_reservation_api.service.TicketService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/theaters/{theaterId}/screens/{screenId}/movie-schedules/{movieScheduleId}/tickets")
@RequiredArgsConstructor
@Log4j2
public class TicketController {
    private final TicketService ticketService;

    @GetMapping("")
    public ResponseEntity<List<TicketDto>> getAllTicketsByMovieScheduleId(@PathVariable UUID movieScheduleId) {
        List<TicketDto> tickets = ticketService.getAllTicketsByMovieScheduleId(movieScheduleId);
        return ResponseEntity.status(HttpStatus.OK).body(tickets);
    }

    @GetMapping("/{ticketId}")
    public ResponseEntity<TicketDto> getTicketById(@PathVariable UUID ticketId) {
        TicketDto ticket = ticketService.getTicketById(ticketId);
        return ResponseEntity.status(HttpStatus.OK).body(ticket);
    }

    @PostMapping("")
    public ResponseEntity<TicketDto> createTicket(@PathVariable UUID movieScheduleId,
            @RequestBody TicketRequest ticketRequest) {
        UUID userId = UUID.fromString(SecurityContextHolder.getContext().getAuthentication().getName());
        TicketDto createdTicket = ticketService.createTicket(userId, ticketRequest.getSeatId(),
                movieScheduleId);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTicket);
    }

    @DeleteMapping("/{ticketId}")
    public ResponseEntity<Void> deleteTicket(@PathVariable UUID ticketId) {
        ticketService.deleteTicket(ticketId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
