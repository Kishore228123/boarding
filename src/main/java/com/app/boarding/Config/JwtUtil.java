package com.app.boarding.Config;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	@Value("${jwt.secret}")
	private String secret;
    
	private Key getSigningKey() {
	    return Keys.hmacShaKeyFor(secret.getBytes());
	}
	private final long validityInMilliSec = 2*60*60*1000;
	public String generateToken(String userName) {
		Date now = new Date();
		return Jwts.builder()
				.setSubject(userName)
				.setIssuedAt(now)
				.setExpiration(new Date(now.getTime() + validityInMilliSec))
				.signWith(getSigningKey(),SignatureAlgorithm.HS256)
				.compact();
	}
	 public String extractUsername(String token) {
		 try {
	            return Jwts.parserBuilder()
	                    .setSigningKey(getSigningKey())
	                    .build()
	                    .parseClaimsJws(token)
	                    .getBody()
	                    .getSubject();
	        } catch (JwtException e) {
	            System.out.println("JWT error: " + e.getMessage());
	            return null;
	        }
	  }
	  public boolean validateToken(String token, UserDetails userDetails) {
	        String username = extractUsername(token);
	        Date expiration = Jwts.parserBuilder()
	                              .setSigningKey(getSigningKey())
	                              .build()
	                              .parseClaimsJws(token)
	                              .getBody()
	                              .getExpiration();

	        return username.equals(userDetails.getUsername())
	            && expiration.after(new Date());
	  }
	 
}