package demo.ss8_2.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookTicketRequest {
    private String flightNumber;
    private String passengerName;
}