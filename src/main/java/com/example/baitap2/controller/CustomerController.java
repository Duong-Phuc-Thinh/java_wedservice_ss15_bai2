package com.example.baitap2.controller;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CustomerController {

    @GetMapping("/customers")
    public List<String> customers() {
        return List.of("Alice Nguyen", "Bao Tran", "Chi Pham");
    }

    @PostMapping("/tickets")
    public Map<String, String> createTicket(Principal principal) {
        return Map.of(
            "message", "Ticket created",
            "createdBy", principal.getName()
        );
    }
}
