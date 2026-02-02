package org.aamec.project.agriconnect_hub.service;

import lombok.RequiredArgsConstructor;
import org.aamec.project.agriconnect_hub.exception.GenericException;
import org.aamec.project.agriconnect_hub.model.AuthRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class LoginService {
    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    public Map<String, String> authenticateAndGetToken(AuthRequest authRequest) throws GenericException {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
        );
        if (authentication.isAuthenticated()) {

            Map<String,String> output = new HashMap<>();
            output.put("token", jwtService.generateToken(authRequest.getEmail()));
            output.put("loginuser",authentication.getName());

            return output;
        } else {
            throw new GenericException(Map.of("message", "Invalid user request!"));
        }
    }

}
