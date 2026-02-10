package com.User.utility;


import com.User.entity.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.stream.Collectors;

@Component
public class JwtUtils {

    private final SecretKey secretKey;
    private final long jwtExpirationMs;

    public JwtUtils(
            @Value("${jwt.secret}") String jwtSecret,
            @Value("${jwt.expiration}") long jwtExpirationMs
    ) {
        this.secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        this.jwtExpirationMs = jwtExpirationMs;
    }

    public String generateToken(User user) {

        Instant now = Instant.now();

        return Jwts.builder()
                .setSubject(user.getUserEmail())
                .claim("userId", user.getId())
                .claim("roles", user.getRole()
                        .stream()
                        .map(Enum::name)
                        .collect(Collectors.toList()))
                .claim("status", user.getStatus().name())
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusMillis(jwtExpirationMs)))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }
}
