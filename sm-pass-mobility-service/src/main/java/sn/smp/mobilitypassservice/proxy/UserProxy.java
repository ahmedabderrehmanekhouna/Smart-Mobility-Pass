package sn.smp.mobilitypassservice.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "sm-user-service", path = "/sm-user-service")
public interface UserProxy {
    @GetMapping("/{id}")
    User getUserById(@PathVariable("id") Long id);

    record User(Long id) {}
}
