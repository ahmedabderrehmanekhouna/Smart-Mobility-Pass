package sn.smp.mobilitypassservice.proxy;

import java.math.BigDecimal;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "sm-billing-service", path = "/sm-billing-service")
public interface BillingProxy {

    @GetMapping("/account/user/{userId}")
    Account getAccountByUser(@PathVariable("userId") Long userId);

    @PatchMapping("/account/{accountId}/debit/{amount}")
    void debit(@PathVariable("accountId") Long accountId,
               @PathVariable("amount") BigDecimal amount);

    record Account(Long id, Long userId, BigDecimal balance, String status) {}
}