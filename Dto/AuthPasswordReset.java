package com.todolist.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthPasswordReset {
    private String username;
    private String otp;
    private String password;
}
