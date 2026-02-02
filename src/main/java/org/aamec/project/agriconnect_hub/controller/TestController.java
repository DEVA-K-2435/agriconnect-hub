package org.aamec.project.agriconnect_hub.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
@RequiredArgsConstructor
public class TestController {
    @GetMapping("/farmer")
    public String farmer() {
        return "Welcome Farmer!!";
    }
    @GetMapping("/buyer")
    public String buyer() {
        return "Welcome Buyer!!";
    }
    @GetMapping("/labor")
    public String labor() {
        return "Welcome Labor!!";
    }
    @GetMapping("/owner")
    public String owner() {
        return "Welcome Owner!!";
    }
}
