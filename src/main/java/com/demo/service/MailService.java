package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
	public class MailService {

	    @Autowired
	    private JavaMailSender mailSender;

	    public String sendWelcomeEmail(String toEmail) throws Exception {
	        MimeMessage message = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(message, true);
	        helper.setFrom("prachimeshram276@gmail.com");
	        helper.setTo(toEmail);
	        helper.setSubject("Welcome!");
	        helper.setText("Hi, thank you for registering with us.");
	        mailSender.send(message);
	        return "Mail sent";
	    }
	}


