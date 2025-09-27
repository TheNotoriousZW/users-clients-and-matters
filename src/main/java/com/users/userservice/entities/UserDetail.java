package com.users.userservice.entities;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import io.jsonwebtoken.lang.Arrays;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="users")
public class UserDetail implements UserDetails {

    @Builder
    public UserDetail(String firstname, String lastname, String email, String password, String phoneNumber, List<String> roles){
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.roles = roles;
    }

    @Id
    @SequenceGenerator(
        name = "users_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy=GenerationType.AUTO, generator="users_seq")
    private int id;
    private String firstname;
    private String lastname;
    @Column(unique = true)
    private String email;
    private String password;
    @Column(unique = true)
    private String phoneNumber;
    private List<String> roles = new ArrayList<>();

    @Override
    public String getUsername(){
        return this.email;
    }

    @PrePersist
    @PreUpdate
    private void addDefaultRole() {
        if (roles == null) roles = new ArrayList<>();
        if (roles.isEmpty()) roles.add("ROLE_USER");
    }


    @Override
    public Collection<? extends SimpleGrantedAuthority> getAuthorities(){
        if (roles == null || roles.isEmpty()) return List.of();

        return roles.stream()
                    .filter(r -> r != null && !r.isBlank())
                    .map(SimpleGrantedAuthority::new)
                    .toList();
    }

    
}
