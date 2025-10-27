package com.todolist.Jwt;

import org.springframework.stereotype.Component;

@Component
public class OtpUtil {

    public static String generateOtp(){
        int otp=100000 +(int)(Math.random()*900000);
        return String.valueOf(otp);
    }

    public static Long expiretime(long minutes){
        return System.currentTimeMillis()+(minutes*60*1000);
    }
}
