package demo.ss8_2.aspect;

import demo.ss8_2.entity.ErrorLog;
import demo.ss8_2.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class ExceptionLoggingAspect {
    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(pointcut = "execution(* demo.ss8_2.service.*.*(..))", throwing = "ex")
    public void logException(JoinPoint joinPoint, Exception ex) {
        ErrorLog log = new ErrorLog();
        log.setTimestamp(LocalDateTime.now());
        log.setMethodName(joinPoint.getSignature().getName());
        log.setExceptionMessage(ex.getMessage());
        errorLogRepository.save(log);
        System.out.println("[ERROR] " + joinPoint.getSignature().getName() + " -> " + ex.getMessage());
    }
}