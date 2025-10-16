package com.app.boarding.Config;

import java.io.IOException;
import org.springframework.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter{
	
	  @Autowired private JwtUtil jwtUtil;
	  @Autowired private UserDetailsService userDetailsService;

	  @Override
	  protected void doFilterInternal(HttpServletRequest req,
	                                  HttpServletResponse res,
	                                  FilterChain chain)
	      throws ServletException, IOException {
	    String header = req.getHeader(HttpHeaders.AUTHORIZATION);
	    System.out.println("Header : "+header);
	    if (header != null && header.startsWith("Bearer ")) {
	    	System.out.println("going to extract userName!!");
	      String token = header.substring(7);
	      String username = jwtUtil.extractUsername(token);
	      System.out.println("The username : "+username);
	      if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
	        UserDetails user = userDetailsService.loadUserByUsername(username);
	        if (jwtUtil.validateToken(token, user)) {
//	        	It creates an authentication object to permit access
	          UsernamePasswordAuthenticationToken auth =
	            new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
	          auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(req)  );
	          SecurityContextHolder.getContext().setAuthentication(auth);
	        }
	      }
	    }
	    chain.doFilter(req, res);
	  }
}

//okay then we are getting all users from app.properties and storing it in UserProperties class like this right and then return it to userdetailsService right 
//->@Configuration 
//@ConfigurationProperties(prefix = "app")
//public class UserProperties {
//    private List<AppUser> users = new ArrayList<>();
//
//    public List<AppUser> getUsers() {
//        return users;
//    }
//
//    public void setUsers(List<AppUser> users) {
//        this.users = users;
//    }
//}

