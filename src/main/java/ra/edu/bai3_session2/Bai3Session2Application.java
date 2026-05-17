package ra.edu.bai3_session2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bai3Session2Application {

    public static void main(String[] args) {

        SpringApplication.run(Bai3Session2Application.class, args);
        System.out.println("Lesson API started!");
        System.out.println("Support JSON: Accept: application/json");
        System.out.println("Support XML:  Accept: application/xml");
    }

}
