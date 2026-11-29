package com.monenyManager.moneyManager.security;

import com.monenyManager.moneyManager.utils.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


// create method as middleware for verifying token using secret key
@Component
@RequiredArgsConstructor
public class JwtRequestFilter extends OncePerRequestFilter{

    // 1. access  token from header
    //2.  validate is empty or null
    //3. and validate with secretkey if is correctly decoded then call next to authorized controllers
    @Autowired
    private UserDetailsService userDetailsService;
    private final JwtUtils jwtUtils;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        String email = null;
        String jwt = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")){
          //means token exists
            jwt = authHeader.substring(7);
//            System.out.print("jwt received :"+ jwt);
            email = jwtUtils.extractUsername(jwt);
            System.out.print("email received :"+ email);
        }
        if (email !=null && SecurityContextHolder.getContext().getAuthentication() == null){
            UserDetails userDetails = userDetailsService.loadUserByUsername(email);

//            System.out.print("UserDetails :"+UserDetailsService);
            if (jwtUtils.ValidateToken(jwt,email)){
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(email,null,userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

          filterChain.doFilter(request,response);
    }
}
