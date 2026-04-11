package com.klu.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class EmailService {
	
	private JavaMailSender sendMessage;
	
	public String sendEmail(String mailTo,String subject,String body) {
		try {
		SimpleMailMessage message=new SimpleMailMessage();
		message.setTo(mailTo);
		message.setFrom("pavansaiyadlapall@gmail.com");
		message.setSubject(subject);
		message.setText(body);
		sendMessage.send(message);
		return "Email Sent Sucessfully";
		}
		catch(Exception e){
			return "error while sending mail"+e.getMessage();
		}
		
	}

}
