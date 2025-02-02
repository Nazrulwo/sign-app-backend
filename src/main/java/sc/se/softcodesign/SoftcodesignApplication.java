package sc.se.softcodesign;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SoftcodesignApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoftcodesignApplication.class, args);
    }

}
