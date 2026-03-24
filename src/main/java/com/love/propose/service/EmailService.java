package com.love.propose.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendYesMail() {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo("mkarthikeyanmuthu@gmail.com");
            message.setSubject("She said YES ❤️🔥");
            message.setText("Test mail");

            mailSender.send(message);
            System.out.println("MAIL SENT SUCCESS ✅");

        } catch (Exception e) {
            System.out.println("ERROR SENDING MAIL ❌");
            e.printStackTrace();
        }
    }
}