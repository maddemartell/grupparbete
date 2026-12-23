package se.iths.madeleine.grupparbete;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GrupparbeteApplication implements CommandLineRunner {

    @Value("${app.run.enabled:true}")
    private Boolean runEnabled;


    public static void main(String[] args) {

        SpringApplication.run(GrupparbeteApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        if (!runEnabled) {
            return;
        }
    }
}
