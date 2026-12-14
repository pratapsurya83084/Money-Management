package com.monenyManager.moneyManager.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtils {

//    @Value("${jwt.secret}")
    private String SECRET_KEY="mysecretkeymysecretkeymysecretkey123456";

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes()
        );
    }


    public String generateToken(String email) {

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 86400000)   // 24 hours
                )
                .signWith(getSigningKey())
                .compact();

    }


    public String extractUsername(String token) {

        return Jwts.parser()
                .setSigningKey(getSigningKey())
                .parseClaimsJws(token)
                .getBody()
                .getSubject();//return email not username
    }


    private boolean isTokenExpired(String token) {

        Date expiration = Jwts.parser()
                .setSigningKey(getSigningKey())
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();

        return expiration.before(new Date());
    }

    public boolean ValidateToken(String jwt, String email) {
//        System.out.print("username isnull : "+userDetails.getUsername());
        final String username = extractUsername(jwt);
//           System.out.print("username extracted :"+username); //email
//        System.out.print("username obj :"+ userDetails.getUsername());  // it should be email instead of username
        return username.equals(email)
                && !isTokenExpired(jwt);
    }
}
