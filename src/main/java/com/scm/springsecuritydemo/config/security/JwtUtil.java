package com.scm.springsecuritydemo.config.security;

import com.scm.springsecuritydemo.entities.Role;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class JwtUtil {//token generate / validate
    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.expiration}")
    private long expiration;

public String generateToken(String email, Set<Role> roles) {
    Map<String, Object> claims = new HashMap<>();
    claims.put("email", email);
    claims.put("roles", roles.stream().map(Role::name).collect(Collectors.toList()));
    return createToken(claims, email);
}
    public String extractEmail(String token) {
        return extractClaims(token).get("email", String.class);
    }
    public Date extractExpiration(String token) {
    return extractClaims(token).getExpiration();
    }
    public boolean isTokenExpired(String token) {
    return extractExpiration(token).before(new Date());
    }

    public boolean validateToken(String token, UserDetails userDetails) {//extract karta h email fir match karta h
    try{
        final String email = extractEmail(token);
        boolean isTokenExpired = isTokenExpired(token);
        boolean usernameMatches =email.equals(userDetails.getUsername());
        return usernameMatches && isTokenExpired;

    }catch (Exception e) {
        return false;
    }
    }
    public Claims extractClaims(String token)throws JwtException {
    try{
        return Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token).getPayload();
    }catch (SignatureException e){
        throw new JwtException("Invalid JWT signature");
    }
    catch (MalformedJwtException e){
        throw new JwtException("Invalid JWT token");
    }
    catch (ExpiredJwtException e){
        throw new JwtException("JWT token is expired");
    }
    catch (UnsupportedJwtException e){
        throw new JwtException("JWT token is unsupported");
    }
    }
    private SecretKey getSecretKey() {
        byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
        return new SecretKeySpec(bytes, "HmacSHA256");
    }
    private String createToken(Map<String, Object> claims, String email) {
        return Jwts.builder()
                .claims(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+expiration))
                .signWith(SignatureAlgorithm.HS512, getSecretKey())
                .compact();

    }
}
