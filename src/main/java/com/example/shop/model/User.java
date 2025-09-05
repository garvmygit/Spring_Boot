package com.example.shop.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;  // must match loadUserByUsername()

    @Column(nullable = false)
    private String password;  // must match u.getPassword()

    @Column(nullable = false)
    private String role = "USER"; // default role
}
