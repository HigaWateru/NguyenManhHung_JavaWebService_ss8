package demo.ss8_2.controller;

import demo.ss8_2.dto.BookTicketRequest;
import demo.ss8_2.entity.Ticket;
import demo.ss8_2.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;
    @PostMapping("/book")
    public Ticket bookTicket(@RequestBody BookTicketRequest request) {
        if(request.getPassengerName() == null || request.getPassengerName().trim().isEmpty()) {
            throw new RuntimeException("Passenger name cannot be empty");
        }

        return ticketService.bookTicket(request.getFlightNumber(), request.getPassengerName());
    }

    @PostMapping("/cancel/{ticketId}")
    public String cancelTicket(@PathVariable Long ticketId) {
        ticketService.cancelTicket(ticketId);
        return "Ticket canceled";
    }
}