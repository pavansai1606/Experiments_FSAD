package com.klu.service;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.util.OtpGeneration;

@Service
public class OtpService {
	@Autowired
	private EmailOtpService emailOtpService;
	
	private Map <String,String> otpStorage=new HashMap();
	public String sendOtp(String email) {
		String otp=OtpGeneration.getOtp();
		otpStorage.put(email,otp);
		emailOtpService.sendOtpMail(email, otp);
		return "otp sent to mail";
	}
	public String verifyOtp(String email,String enteredOtp) {
		String storedOtp=otpStorage.get(email);
		if(storedOtp==null) {
			return "Otp not found.please request again";
		}
		 if (storedOtp.equals(enteredOtp)) {
	            otpStorage.remove(email);
	            return "OTP Verified Successfully";
	        } else {
	            return "Invalid OTP";
	        }

		
	}
}
