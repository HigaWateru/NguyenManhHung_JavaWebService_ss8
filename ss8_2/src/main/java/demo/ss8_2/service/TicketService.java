package demo.ss8_2.service;

import demo.ss8_2.entity.Ticket;

public interface TicketService {
    Ticket bookTicket(String flightNumber, String passengerName);
    void cancelTicket(Long ticketId);
}