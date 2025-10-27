package com.todolist.Service;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailSander {
    @Autowired
    private final JavaMailSender javaMailSender;


    public MailSander(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public String otpSander(String email,String otp){
    SimpleMailMessage message=new SimpleMailMessage();
    message.setTo(email);
    message.setSubject("Otp Verification");
    message.setText("To verify account please use the otp "+otp +" it will last 10 minutes before expiring");

    javaMailSender.send(message);
    return "Message sand successful"+email;
    }


    public String OtpForPasswordForget(String email,String otp){
        SimpleMailMessage message=new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Otp for forgetting password");
        message.setText("please enter following otp for forgetting password "+otp +" it will last 10 minutes before expiring");

        javaMailSender.send(message);
        return "Message sand successful"+email;
    }
}
