package com.users.userservice.services;

import com.users.userservice.dto.CreateUserRequest;
import com.users.userservice.entities.UserDetail;
import com.users.userservice.exceptionHandling.UserNotFoundException;
import com.users.userservice.repo.UserRepo;

import java.util.List;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServices implements UserDetailsService {

    private final UserRepo userRepo;

    private final PasswordEncoder passwordEncoder;
    
    UserServices(UserRepo userRepo, PasswordEncoder passwordEncoder){
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserDetail> getUsers(){
        return userRepo.findAll();
    }

    public String createUser(CreateUserRequest user) {
        UserDetail newUser = UserDetail.builder()
                                        .firstname(user.getFirstname())
                                        .lastname(user.getLastname())
                                        .email(user.getEmail())
                                        .password(passwordEncoder.encode(user.getPassword()))
                                        .phoneNumber(user.getPhoneNumber())
                                        .build()
                                        ;

        userRepo.save(newUser);
        return "user successfully added";
    }

    @Override
    public UserDetails loadUserByUsername(String username)throws UserNotFoundException{
        if(!userRepo.existsByEmail(username)) throw new UserNotFoundException("user doesnt exist");
        return userRepo.findByEmailIgnoreCase(username);
    }

    

    public UserDetail getUserById(Long id) throws UserNotFoundException{
        UserDetail user = userRepo.findById(id).orElseThrow(() -> new UserNotFoundException("user does not exists"));
        return user;
        
    }

    public boolean userExists(String username){
        return userRepo.existsByEmail(username);
    }


    
}
