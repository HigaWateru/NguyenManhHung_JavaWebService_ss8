package demo.ss8_1.aspect;

import demo.ss8_1.model.InventoryLog;
import demo.ss8_1.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository logRepository;

    @AfterReturning("execution(* demo.ss8_1.service.ProductService.stock*(..)) && args(sku, quantity, username, role)")
    public void logInventoryAction(String sku, Integer quantity, String username, String role) {
        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("STOCK UPDATE");
        log.setDetail("[" + LocalDateTime.now() + "] - User: " + username
                        + " performed inventory update successfully. "
                        + "Quantity changed: " + quantity);

        logRepository.save(log);
    }
}