package demo.ss8_1.repository;

import demo.ss8_1.model.InventoryLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryLogRepository
        extends JpaRepository<InventoryLog, Long> {
}