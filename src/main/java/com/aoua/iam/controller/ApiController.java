package com.aoua.iam.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.Map;


@RestController
public class ApiController {


    @GetMapping("/public")
    public Map<String, String> publicEndpoint() {
        return Map.of("message", "This is a public endpoint");
    }


    @GetMapping("/private")
    public Map<String, Object> privateEndpoint(@AuthenticationPrincipal Jwt jwt) {
        return Map.of(
                "message", "This is a protected endpoint",
                "subject", jwt.getSubject(),
                "claims", jwt.getClaims()
        );
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // Return your login view
    }
}