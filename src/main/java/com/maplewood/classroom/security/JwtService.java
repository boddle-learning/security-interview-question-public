package com.maplewood.classroom.security;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private final SecretKey key;
    private final Duration ttl;
    private final ObjectMapper json;

    public JwtService(
            @Value("${app.jwt.secret}") String secret, @Value("${app.jwt.ttl-hours}") long ttlHours, ObjectMapper json) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.ttl = Duration.ofHours(ttlHours);
        this.json = json;
    }

    public String issue(long userId, String role) {
        Instant now = Instant.now();
        return Jwts.builder()
                .subject(Long.toString(userId))
                .claim("role", role)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(ttl)))
                .signWith(key)
                .compact();
    }

    public CurrentUser parse(String token) {
        try {
            JsonNode payload = json.readTree(Base64.getUrlDecoder().decode(token.split("\\.")[1]));
            return new CurrentUser(payload.get("sub").asLong(), payload.get("role").asText());
        } catch (IOException | RuntimeException e) {
            throw new IllegalArgumentException("Malformed token", e);
        }
    }
}
