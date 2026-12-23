package sn.smartmobility.userservice.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.smartmobility.userservice.dto.ApiResponse;
import sn.smartmobility.userservice.dto.UserRequest;
import sn.smartmobility.userservice.dto.UserResponse;
import sn.smartmobility.userservice.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/sm-user-service")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Value("${server.port}")
    private String serverPort;

    @Value("${spring.application.name}")
    private String applicationName;

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody UserRequest request) {
        log.info("Endpoint POST /sm-user-service [create] | Requête reçue | Instance: {} | Port: {}",
                applicationName, serverPort);
        service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(201, "User created"));
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findById(@PathVariable Long id) {
        log.info("Endpoint GET /sm-user-service [findById] | Requête reçue | Instance: {} | Port: {}",
                applicationName, serverPort);
        return ResponseEntity.ok(service.findById(id));
    }


    @GetMapping
    public ResponseEntity<List<UserResponse>> findAll() {
        log.info("Endpoint GET /sm-user-service [findAll] | Requête reçue | Instance: {} | Port: {}",
                applicationName, serverPort);
        return ResponseEntity.ok(service.findAll());
    }


    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> update(@PathVariable Long id,
                                              @Valid @RequestBody UserRequest request) {
        log.info("Endpoint PUT /sm-user-service [update] | Requête reçue | Instance: {} | Port: {}",
                applicationName, serverPort);
        service.update(id, request);
        return ResponseEntity.ok(new ApiResponse(200, "User update"));
    }
}