package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class EmailOtpService {
	@Autowired
	private JavaMailSender mailSender;
	
	public  void sendOtpMail(String toEmail,String otp) {
		SimpleMailMessage message=new SimpleMailMessage();
		message.setFrom("pavansaiyadlapall@gmail.com");
		message.setTo(toEmail);
		message.setSubject("OTP Verification");
		message.setText("your otp is :"+otp+" \n don't share to any one");
		mailSender.send(message);
	}

}
