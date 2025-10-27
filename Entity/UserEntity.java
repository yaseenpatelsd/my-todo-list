package com.todolist.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user")
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "username" , nullable = true,unique = true)
    private String username;
    @Column( name = "password", nullable = true)
    private String password;
    @Column(name = "email" ,unique = true,nullable = true)
    private String email;
    private String role="USER";

    private String otp;
    private Long expiretime;
    private Boolean enable;
}
