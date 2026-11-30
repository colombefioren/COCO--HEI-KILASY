package hei.school;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class KilasyApplication {

    public static void main(String[] args) {
        SpringApplication.run(KilasyApplication.class, args);
    }
}

/**
 * Sends a text message. The grading code only knows this interface, not the SMS provider.
 */
interface SmsSender {

    void send(String phoneNumber, String message);
}

/**
 * Simulated SMS provider: writes the message in the logs. Replace this class once a provider is chosen.
 */
@Component
class LogSmsSender implements SmsSender {

    @Override
    public void send(String phoneNumber, String message) {
        System.out.println("[SMS] " + phoneNumber + " : " + message);
    }
}
