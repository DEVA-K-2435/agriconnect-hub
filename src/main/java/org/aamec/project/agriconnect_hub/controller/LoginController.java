package org.aamec.project.agriconnect_hub.controller;

import lombok.RequiredArgsConstructor;
import org.aamec.project.agriconnect_hub.exception.GenericException;
import org.aamec.project.agriconnect_hub.model.AuthRequest;
import org.aamec.project.agriconnect_hub.service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }

    @PostMapping("/token")
    public ResponseEntity<Map<String, String>> authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
        try{
            return ResponseEntity.ok(loginService.authenticateAndGetToken(authRequest));
        } catch (GenericException genericException) {
            return ResponseEntity.badRequest().body(genericException.getExceptionMessages());
        }
    }

}
