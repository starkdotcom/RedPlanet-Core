package com.air.apigateway.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Collection;
import java.util.Date;

//import static com.air.identityservice.services.JwtService.getSignKey;

@Component
public class JwtUtil {
    private final String SECRET = "z6f2mX7P9kQ4sV8nY3tR5wB1cH0eL2uDqA9JxM8KpF3N6GvT1rZ4yW7U0oS5dC2h";
    private SecretKey key=Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET));


    // 🔹 Extract username
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    // 🔹 Extract role (if present)
    public String extractRole(String token) {
        Object role = getClaims(token).get("role");
        System.out.println("Extracting role");
        return role != null ? role.toString() : null;
    }
    public boolean validateToken(String token) {

        System.out.println("validating token");
        try{
            return !getClaims(token).getExpiration().before(new Date());
        }catch(Exception e){
            System.out.println("❌ JWT Validation Failed: " + e.getMessage()); // Look for this in Docker logs
            return false;
        }
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public Collection<? extends GrantedAuthority> getAuthorities(String token) {
        return null;
    }
}
