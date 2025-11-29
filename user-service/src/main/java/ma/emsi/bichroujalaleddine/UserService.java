package ma.emsi.bichroujalaleddine;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
@Slf4j
@SpringBootApplication
public class UserService {
    public static void main(String[] args) {
        ApplicationContext applicationContext = SpringApplication.run(UserService.class);
        log.info("Profile {} ",applicationContext.getEnvironment().getActiveProfiles());
    }
}