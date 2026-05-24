package demo.ss8_2.aspect;

import demo.ss8_2.entity.Flight;
import demo.ss8_2.entity.Ticket;
import demo.ss8_2.repository.FlightRepository;
import demo.ss8_2.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class CancelTicketRuleAspect {
    private final TicketRepository ticketRepository;

    @Before("execution(* demo.ss8_2.service.TicketService.cancelTicket(Long)) && args(ticketId)")
    public void validateCancel(Long ticketId) {
        Ticket ticket = ticketRepository.findByIdWithFlight(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        
        LocalDateTime departureTime = ticket.getFlight().getDepartureTime();
        if(Duration.between(LocalDateTime.now(), departureTime).toHours() < 24) {
            throw new RuntimeException("Cannot cancel ticket within 24 hours of departure");
        }
        System.out.println("[AOP] Cancel validation passed for ticket: " + ticketId);
    }
}