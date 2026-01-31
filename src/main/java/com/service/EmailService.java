package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender mailSender;
	
	public void sendBirthdayEmail(String toEmail, String empname) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(toEmail);
		message.setSubject("Happy Birthday");
		message.setText("Dear "+empname+",\n\n Wishing you a very Happy Birthday\n\n"+"Best regards,\n"+"Vaishnavi");
		
		mailSender.send(message);
	}
	

}