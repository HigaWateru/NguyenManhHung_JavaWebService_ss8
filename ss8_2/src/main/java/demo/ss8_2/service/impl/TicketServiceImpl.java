package demo.ss8_2.service.impl;

import demo.ss8_2.entity.Flight;
import demo.ss8_2.entity.Ticket;
import demo.ss8_2.repository.FlightRepository;
import demo.ss8_2.repository.TicketRepository;
import demo.ss8_2.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {
    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    @Override
    public Ticket bookTicket(String flightNumber, String passengerName) {
        Flight flight = flightRepository.findByFlightNumber(flightNumber).orElseThrow(() ->
                        new RuntimeException("Flight not found"));

        if (flight.getAvailableSeats() <= 0) throw new RuntimeException("No seats available");

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);
        Ticket ticket = Ticket.builder()
                .passengerName(passengerName)
                .flight(flight)
                .status("BOOKED")
                .build();

        return ticketRepository.save(ticket);
    }

    @Override
    public void cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(() -> new RuntimeException("Ticket not found"));
        ticket.setStatus("CANCELED");
        ticketRepository.save(ticket);
    }
}