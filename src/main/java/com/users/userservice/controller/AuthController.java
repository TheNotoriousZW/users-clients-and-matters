package com.users.userservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.users.userservice.services.UserServices;

import jakarta.validation.Valid;

import com.users.userservice.dto.AuthenticateUserRequest;
import com.users.userservice.dto.CreateUserRequest;
import com.users.userservice.entities.UserDetail;
import com.users.userservice.securityconfig.JwtUtil;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private UserServices userService;
    private AuthenticationManager authenticationManager;
    private PasswordEncoder encoder;
    private JwtUtil jwtUtils;

    AuthController(UserServices userService,
                    AuthenticationManager authenticationManager,
                    PasswordEncoder passwordEncoder,
                    JwtUtil jwtUtils){

        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.encoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserDetail>> getAllUsers(){
        return ResponseEntity.ok().body(userService.getUsers());
    }

    @PostMapping("/register")
    public ResponseEntity<String> createNewUser(@Valid @RequestBody CreateUserRequest user){
        if (userService.userExists(user.getEmail())){
            return ResponseEntity.ok().body("user already exists");
        }
        return ResponseEntity.ok().body(userService.createUser(user));
    }

    @PostMapping("/signin")
    public ResponseEntity<String> authenticateUser(@Valid @RequestBody AuthenticateUserRequest authRequest){
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
        );

        final UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return ResponseEntity.ok().body(jwtUtils.generateToken(userDetails.getUsername()));
    }

    @GetMapping("/getUser/{id}")
    public ResponseEntity<UserDetail> getUser(@PathVariable Long id){
        return ResponseEntity.ok().body(userService.getUserById(id));
    }
}