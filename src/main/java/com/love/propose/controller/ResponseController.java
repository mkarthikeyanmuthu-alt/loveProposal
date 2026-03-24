package com.love.propose.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.love.propose.service.EmailService;

@CrossOrigin(origins = "*")
@RestController
public class ResponseController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/response")
    public String handleResponse(@RequestParam String answer) {

        System.out.println("API HIT ✅");

        if ("yes".equalsIgnoreCase(answer)) {
            emailService.sendYesMail();
            return "Success";
        }

        return "Ignored 😅";
    }
}