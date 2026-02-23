package com.scm.springsecuritydemo.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;
    //one user can have many roles
    @ElementCollection(fetch = FetchType.EAGER)//eager matlab sab load kar liya uski need thi ya nhi ,eager loading me app
    //ek baar me sab load karlete h dubara load karne ki jarurat nahi hoti,lazy loading me baar baar join karna padta h
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "user_roles",joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role")
    private Set<Role> roles;
}
