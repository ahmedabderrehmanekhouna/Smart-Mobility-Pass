package sn.smartmobility.billingservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SmBillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmBillingServiceApplication.class, args);
    }
}
