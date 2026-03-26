package com.example.testeparaasaulas.APIRelatedStuff.Security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import java.util.Date;

@Service
public class JWTService {

    private String chave = "qwertyuiopasdfghjklçzxcvbnm1234567890-==-0987654321";

    public String generateToken(String email){
        return Jwts.builder()
                .setSubject(email) // quem é o usuário
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 86400000)
                )
                .signWith(Keys.hmacShaKeyFor(chave.getBytes()))
                .compact();
    }

    public String getEmailFromToken(String token){
        return Jwts.parserBuilder()
                .setSigningKey(chave.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
