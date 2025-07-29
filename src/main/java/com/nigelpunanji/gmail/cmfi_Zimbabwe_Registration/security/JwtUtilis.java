package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.security;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.User;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.Map;

@Slf4j
@Component
public class JwtUtilis {
    @Value("${app.jwt.secret}")
    private String secretKey;

    @Value("${app.jwt.expireAfterMs}")
    private String expireAfter;

    public String getTokenFromHeader(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    public String generateToken(User user) {
        return Jwts.builder()
                .claim("role", user.getRole().name())
                .claim("id", user.getId())
                .setSubject(user.getUsername())
                .setExpiration(new Date(System.currentTimeMillis() + Long.parseLong(expireAfter)))
                .signWith(key())
                .compact();
    }

    public Object getClaimFromJwtToken(String token, String claim) {
        Map<String, Object> claims = Jwts.parser()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody();


        Object claimValue = claims.get(claim);
        if (claimValue instanceof String) {
            return claimValue;
        } else if (claimValue instanceof Number) {
            return claimValue.toString();
        }
        throw new ClassCastException("Claim " + claim + " is not of type String or Number");
    }

    public String getUsernameFromJwtToken(String token) {
        return Jwts.parser()
                .setSigningKey(key())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean isValidJwtToken(String token) {
        try {
            log.debug("Validating Token: {}", token);
            Jwts.parser()
                    .setSigningKey(key())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (MalformedJwtException ex) {
            log.error("JWT Malformed therefore invalid, {}", ex.getMessage());
        } catch (ExpiredJwtException ex) {
            log.error("JWT is expired, {}", ex.getMessage());
        } catch (UnsupportedJwtException ex) {
            log.error("Provided JWT is unsupported, {}", ex.getMessage());
        } catch (IllegalArgumentException ex) {
            log.error("Claims missing from JWT, {}", ex.getMessage());
        }
        return false;
    }

    private Key key() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey));
    }
}