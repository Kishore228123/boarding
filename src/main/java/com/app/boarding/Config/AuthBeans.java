package com.app.boarding.Config;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;

//
//@Configuration
//public class AuthBeans {

//    @Value("${spring.security.user.password}")
//    private String password;
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
  // if you need a custom user loader, implement UserDetailsService here
//  @Bean
//  public UserDetailsService userDetailsService() {
//	  
//    return username -> {
//      // Spring Boot auto-creates an in-memory user named in props,
//      // so you can delegate to the default
//      return User.withUsername(username)
//                 .password("$2a$10$YiIOSEmv.NWB/lkhkEjRyeNI6nzAVSVupQzt9FLheAvoVLOHY8gHK")  // match your app.properties
//                 .authorities(Collections.emptyList()) 
//                 .build();
//    };
//  }
//}