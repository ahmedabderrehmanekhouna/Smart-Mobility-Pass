package sn.smartmobility.billingservice.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import sn.smartmobility.billingservice.dto.UserResponse;

/**
 * Client Feign vers sm-user-service.
 * Le nom "sm-user-service" est resolu par Eureka + Spring Cloud LoadBalancer :
 * aucune adresse IP ni port n'est ecrit en dur.
 */
@FeignClient(name = "sm-user-service", path = "/sm-user-service")
public interface UserProxy {

    @GetMapping("/{id}")
    UserResponse getUserById(@PathVariable("id") Long id);
}
