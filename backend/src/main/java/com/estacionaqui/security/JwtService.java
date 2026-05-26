package com.estacionaqui.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.*;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${security.jwt.secret}") private String secretKey;
    @Value("${security.jwt.expiration}") private Long jwtExpiration;
    @Value("${security.jwt.refresh-expiration}") private Long refreshExpiration;

    public String generateToken(UserDetails u) { return build(u, jwtExpiration); }
    public String generateRefreshToken(UserDetails u) { return build(u, refreshExpiration); }

    private String build(UserDetails u, Long exp) {
        return Jwts.builder().subject(u.getUsername())
            .issuedAt(new Date()).expiration(new Date(System.currentTimeMillis() + exp))
            .signWith(key()).compact();
    }

    public boolean isTokenValid(String token, UserDetails u) {
        return extractUsername(token).equals(u.getUsername()) && !isExpired(token);
    }

    public String extractUsername(String token) { return claim(token, Claims::getSubject); }
    private boolean isExpired(String t) { return claim(t, Claims::getExpiration).before(new Date()); }
    public <T> T claim(String t, Function<Claims,T> fn) {
        return fn.apply(Jwts.parser().verifyWith(key()).build().parseSignedClaims(t).getPayload());
    }
    private SecretKey key() { return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey)); }
    public Long getExpiration() { return jwtExpiration; }
}
