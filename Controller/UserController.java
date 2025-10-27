package com.todolist.Controller;

import com.razorpay.RazorpayException;
import com.todolist.Dto.*;
import com.todolist.Entity.UserEntity;
import com.todolist.Jwt.JwtUtil;

import com.todolist.Jwt.OtpUtil;
import com.todolist.Repository.UserRepository;
import com.todolist.Service.MailSander;
import com.todolist.Service.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class UserController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ServiceImpl service;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private MailSander mailSander;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest authRequest) {
        UserEntity user = new UserEntity();
        user.setUsername(authRequest.getUsername());
        user.setPassword(passwordEncoder.encode(authRequest.getPassword()));
        user.setEmail(authRequest.getEmail());

        String otp = OtpUtil.generateOtp();
        long expiretime = OtpUtil.expiretime(10);

        mailSander.otpSander(authRequest.getEmail(), otp);

        user.setOtp(otp);
        user.setExpiretime(expiretime);
        user.setEnable(false);

        userRepository.save(user);
        return ResponseEntity.ok("register successfully");
    }

    @PostMapping("/account-verification")
    public ResponseEntity<?> accountverifcation(@RequestBody AuthVerificationDto authVerificationDto) {
        try {
            UserEntity user = userRepository.findByUsername(authVerificationDto.getUsername())
                    .orElseThrow(() -> new UsernameNotFoundException("User does not exist "));

            if (user.getEnable()) {
                return ResponseEntity.ok("Account is already verified");
            }

            String otp = authVerificationDto.getOtp();

            if (user.getExpiretime() != null && user.getOtp() != null && user.getOtp().equals(otp) && user.getExpiretime() > System.currentTimeMillis()) {
                user.setEnable(true);
                user.setOtp(null);
                user.setExpiretime(null);
            }
            userRepository.save(user);
            return ResponseEntity.ok("Account Verified now you can log in");
        } catch (Exception e) {
            return ResponseEntity.ok("Account Verification fails " + e.getMessage());
        }
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody AuthPasswordReset passwordReset) {
        String otp = OtpUtil.generateOtp();
        Long expiredate = OtpUtil.expiretime(10);


        UserEntity user = userRepository.findByUsername(passwordReset.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User name does now exist"));

        mailSander.OtpForPasswordForget(user.getEmail(), otp);

        user.setOtp(otp);
        user.setExpiretime(expiredate);

        userRepository.save(user);
        return ResponseEntity.ok("Email is sand please check your inbox");
    }

    @PostMapping("/password-change")
    public ResponseEntity<?> passwordChange(@RequestBody AuthPasswordReset authPasswordReset) {
        String otp = authPasswordReset.getOtp();
        String username = authPasswordReset.getUsername();
        String newPassword = authPasswordReset.getPassword();


        UserEntity user = userRepository.findByUsername(authPasswordReset.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User name not exist "));

        if (user.getOtp() == null && user.getExpiretime() == null) {
            return ResponseEntity.ok("either otp is valid or time expire");
        }
        if (!user.getOtp().equals(otp)) {
            return ResponseEntity.ok("Otp not valid");
        }
        if (user.getExpiretime() < System.currentTimeMillis()) {
            return ResponseEntity.ok("Otp time is expire please try again");
        }

        user.setOtp(null);
        user.setExpiretime(null);
        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);
        return ResponseEntity.ok("Password is change successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) {
        UserEntity user = userRepository.findByUsername(authRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Cant find username"));

        if (user.getEnable().equals(false)) {
            return ResponseEntity.ok("Account not Verified please verify first ");
        }
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();  // Corrected here
        }

        String token = jwtUtil.generateToken(authRequest.getUsername());
        return ResponseEntity.ok(new AuthResponse(token));
    }


    @GetMapping("/profile")
    public ResponseEntity<?> profile(Authentication auth) {
        return ResponseEntity.ok("Hello " + auth.getName() + "!");
    }

    @GetMapping("/home")
    public ResponseEntity<?> home(Authentication auth) {
        // 'auth' is injected by Spring Security if JWT is valid
        if (auth != null) {
            return ResponseEntity.ok("Welcome to Home Page, " + auth.getName() + "!");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }

    }

}
