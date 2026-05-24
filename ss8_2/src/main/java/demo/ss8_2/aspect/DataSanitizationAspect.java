package demo.ss8_2.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DataSanitizationAspect {

    @Around("execution(* demo.ss8_2.service.TicketService.bookTicket(..))")
    public Object sanitizePassengerName(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        if (args.length >= 2 && args[1] instanceof String) {
            String passengerName = (String) args[1];
            if (passengerName != null) {
                passengerName = passengerName.trim().toUpperCase();
                args[1] = passengerName;
                System.out.println("[AOP] Normalized Passenger Name: " + passengerName);
            }
        }
        return joinPoint.proceed(args);
    }
}