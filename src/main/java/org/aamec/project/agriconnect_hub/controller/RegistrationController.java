package org.aamec.project.agriconnect_hub.controller;

import lombok.RequiredArgsConstructor;
import org.aamec.project.agriconnect_hub.exception.GenericException;
import org.aamec.project.agriconnect_hub.model.UserRequest;
import org.aamec.project.agriconnect_hub.service.RegistrationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/register")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping
    public ResponseEntity<Map<String, String>> registerNewUser(@RequestBody UserRequest userRequest) {
        try {
            return ResponseEntity.ok(registrationService.registerUser(userRequest));
        } catch (GenericException genericException) {
            return ResponseEntity.badRequest().body(genericException.getExceptionMessages());
        }

    }

}
