package org.aamec.project.agriconnect_hub.service;

import lombok.RequiredArgsConstructor;
import org.aamec.project.agriconnect_hub.entities.UserInfo;
import org.aamec.project.agriconnect_hub.exception.GenericException;
import org.aamec.project.agriconnect_hub.model.UserRequest;
import org.aamec.project.agriconnect_hub.repository.UserInfoRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final UserInfoRepository userInfoRepository;
    private final PasswordEncoder passwordEncoder;

    // Add any additional methods for registering or managing users
    public Map<String, String> registerUser(UserRequest userRequest) throws GenericException {
        if (userInfoRepository.findByEmail(userRequest.getEmail()).isPresent()) {
            throw new GenericException(Map.of("message", "Email already exists"));
        }
        UserInfo userInfo = new UserInfo();
        userInfo.setName(userRequest.getName());
        userInfo.setEmail(userRequest.getEmail());
        // Encrypt password before saving
        userInfo.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        userInfo.setRoles(userRequest.getRoles());
        userInfoRepository.save(userInfo);
        return Map.of("message", "User added successfully!");
    }
}
