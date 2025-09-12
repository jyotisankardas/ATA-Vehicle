package com.example.demo.security;


import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.List;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
	 public class Jwtutill {
	  
	
	    // private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256); // Use secure storage in production
	     private final long expirationMs = 3600000; // 1 hour
	     private static final String SECRET = "a-string-secret-at-least-256-bits-long";
	   //  private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
	     Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
	     Date d1 = new Date();
	     public String generateToken(String username, List<String> roles) {
	         return Jwts.builder()
	             .setSubject(username)
	             .claim("roles", roles)
	             .setIssuedAt(new Date())
	             .setExpiration(new Date(d1.getTime() + expirationMs))
	             .signWith(key)
	             .compact();
	     }
	  
	     public boolean validateToken(String token) {
	         try {
	             Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
	             return true;
	         } catch (JwtException e) {
	             return false;
	         }
	     }
	     
	     public String getUsername(String token) {
	         return Jwts.parserBuilder().setSigningKey(key).build()
	             .parseClaimsJws(token).getBody().getSubject();
	     }
	  
	     public List<String> getRoles(String token) {
	         return (List<String>) Jwts.parserBuilder().setSigningKey(key).build()
	             .parseClaimsJws(token).getBody().get("roles");
	     }
	     
	 }
	  