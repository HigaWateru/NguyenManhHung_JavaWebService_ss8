package demo.ss8_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class Ss82Application {

    public static void main(String[] args) {
        SpringApplication.run(Ss82Application.class, args);
    }

}
