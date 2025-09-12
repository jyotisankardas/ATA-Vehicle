package com.example.demo.security;
 
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtAuthndicator extends OncePerRequestFilter {
 

	private Jwtutill jwtUtil;
	
	   public JwtAuthndicator(Jwtutill jwtUtil) {
		this.jwtUtil=jwtUtil;
	}
 


//
//	   @Override
//	    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
//	        String path = request.getRequestURI();
//	        return path.equals("/customer/customerregiseter");
//	    }
//
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String header = request.getHeader("Authorization");
 
		if (header != null && header.startsWith("Bearer ")) {
			String  token = header.substring(7);
			String username = jwtUtil.getUsername(token);
			List<String> roles = jwtUtil.getRoles(token);
 


			if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
				System.out.println("inside jwt :::::::::::::::::::::::::::::::");
				
	            if (jwtUtil.validateToken(token)) {
	            	List<SimpleGrantedAuthority> authorities = roles.stream().map(SimpleGrantedAuthority::new)
							.collect(Collectors.toList());
 
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, 
							null,authorities);
					//authToken.setDetails(token);
					
	                SecurityContextHolder.getContext().setAuthentication(authToken);
	                Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	               
	                System.out.println(authentication);
	               
	               
	            }
			}
		}
		filterChain.doFilter(request, response);
	}
	
	
}
 
 