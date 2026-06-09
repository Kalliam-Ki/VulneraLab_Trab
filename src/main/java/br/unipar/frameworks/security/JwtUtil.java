package br.unipar.frameworks.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    // Gera uma chave segura para HS256 (em produção injete via propriedade)
    private final SecretKey secretKey = Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS256);
    private final long expirationMs = 3600000; // 1 hora


    // Geração de token JWT com email e role.
    
    public String generateToken(String email, String role) {
        Date now = new Date();
        return Jwts.builder()
                .subject(email)
                .claim("role", role)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expirationMs))
                .signWith(secretKey)
                .compact();
    }

    // Extração dos claims do token.
    
    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)   // define a chave de verificação
                .build()
                .parseSignedClaims(token) // parseSignedClaims substitui parseClaimsJws
                .getPayload();
    }

    // Validação da assinatura e estrutura do token.
    
    public boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}