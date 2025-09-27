package com.users.userservice.securityconfig;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.users.userservice.entities.UserDetail;
import com.users.userservice.services.UserServices;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@Getter
@NoArgsConstructor
public class JwtFilter extends OncePerRequestFilter{

    private JwtUtil jwtUtil;

    private UserServices userService;

    public static final String BEARER = "Bearer ";

    @Autowired
    public JwtFilter(JwtUtil jwtUtil, UserServices userService){
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }
    
    @Override
    public void doFilterInternal(HttpServletRequest req, 
                                HttpServletResponse res, 
                                FilterChain filterChain) throws IOException, ServletException{

                    try{
                        String jwt = parse(req);
                        if(jwt != null && jwtUtil.validateToken(jwt)){
                            final String username = jwtUtil.parseToken(jwt);
                            final UserDetails user = userService.loadUserByUsername(username);

                            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                            authenticationToken.setDetails(new WebAuthenticationDetailsSource()
                                                                         .buildDetails(req));

                            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                        }
                    } catch(Exception e){
                        log.error("Jwt Filter error",e);
                    }
                    filterChain.doFilter(req, res);
                }

    private String parse(HttpServletRequest request){
        String headerAuth = request.getHeader("Authorization");
        if (headerAuth != null && headerAuth.startsWith(BEARER)){
            return headerAuth.substring(BEARER.length());
        }
        return null;
    }
}
