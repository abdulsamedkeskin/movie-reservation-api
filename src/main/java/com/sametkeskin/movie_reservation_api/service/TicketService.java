package com.sametkeskin.movie_reservation_api.service;

import java.sql.Timestamp;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.sametkeskin.movie_reservation_api.dto.ticket.TicketDto;
import com.sametkeskin.movie_reservation_api.exception.NotAvailableException;
import com.sametkeskin.movie_reservation_api.exception.NotFoundException;
import com.sametkeskin.movie_reservation_api.model.MovieSchedule;
import com.sametkeskin.movie_reservation_api.model.Seat;
import com.sametkeskin.movie_reservation_api.model.Ticket;
import com.sametkeskin.movie_reservation_api.model.User;
import com.sametkeskin.movie_reservation_api.repository.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final ModelMapper modelMapper;
    private final TicketRepository ticketRepository;
    private final UserService userService;
    private final SeatService seatService;
    private final MovieScheduleService movieScheduleService;

    public List<TicketDto> getAllTicketsByMovieScheduleId(UUID movieScheduleId) {
        MovieSchedule movieSchedule = movieScheduleService.getMovieScheduleByIdEntity(movieScheduleId);
        List<Ticket> tickets = movieSchedule.getTickets();
        return tickets.stream()
                .map(ticket -> modelMapper.map(ticket, TicketDto.class))
                .toList();
    }

    public TicketDto getTicketById(UUID ticketId) {
        Ticket ticket = ticketRepository.findByTicketId(ticketId)
                .orElseThrow(() -> new NotFoundException("Ticket not found"));
        return modelMapper.map(ticket, TicketDto.class);
    }

    public static String generateRandomCharacters(int length) {
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder result = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(characters.length());
            result.append(characters.charAt(randomIndex));
        }

        return result.toString();
    }

    public TicketDto createTicket(UUID userId, UUID seatId, UUID movieScheduleId) {
        User user = userService.getUserByIdEntity(userId);
        Seat seat = seatService.getSeatByIdEntity(seatId);
        if (seat.isSeatIsAvailable() == false) {
            throw new NotAvailableException("Seat is not available");
        }
        MovieSchedule movieSchedule = movieScheduleService.getMovieScheduleByIdEntity(movieScheduleId);
        if (movieSchedule.getMovieScheduleStartTime().before(new Timestamp(System.currentTimeMillis()))) {
            throw new NotAvailableException("Movie has already started");
        }
        Ticket ticket = new Ticket();
        ticket.setUser(user);
        ticket.setSeat(seat);
        ticket.setMovieSchedule(movieSchedule);
        ticket.setTicketPricePaid(movieSchedule.getMovieSchedulePrice());
        ticket.setTicketCode(generateRandomCharacters(6));
        Ticket savedTicket = ticketRepository.save(ticket);
        seatService.updateSeatStatus(seatId, false);
        return modelMapper.map(savedTicket, TicketDto.class);
    }

    public void deleteTicket(UUID ticketId) {
        Ticket ticket = ticketRepository.findByTicketId(ticketId)
                .orElseThrow(() -> new NotFoundException("Ticket not found"));
        seatService.updateSeatStatus(ticket.getSeat().getSeatId(), true);
        ticketRepository.delete(ticket);
    }

}
