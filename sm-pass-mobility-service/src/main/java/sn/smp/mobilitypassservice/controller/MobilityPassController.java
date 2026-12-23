package sn.smp.mobilitypassservice.controller;

import sn.smp.mobilitypassservice.dto.*;
import sn.smp.mobilitypassservice.entity.*;
import sn.smp.mobilitypassservice.service.MobilityPassService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sm-mobility-pass-service")
public class MobilityPassController {
    private final MobilityPassService service;

    public MobilityPassController(MobilityPassService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiMessage> create(@RequestBody PassRequest request) {
        service.create(request);
        return ResponseEntity.status(201).body(new ApiMessage(201, "Pass created successfully !"));
    }

    @GetMapping("/{id}")
    public MobilityPass find(@PathVariable("id") Long id) {
        return service.find(id);
    }

    @PatchMapping("/{id}/{status}")
    public ApiMessage changeStatus(@PathVariable("id") Long id,
                                   @PathVariable("status") PassStatus status) {
        service.changeStatus(id, status);
        String action = status == PassStatus.ACTIVE ? "reactivated" : "suspended";
        return new ApiMessage(200, "Pass " + action + " successfully !");
    }
}
