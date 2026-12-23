package sn.smp.mobilitypassservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SmPassMobilityServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmPassMobilityServiceApplication.class, args);
    }
}
