package com.example.Microshopx_core_service.service;

import com.example.Microshopx_core_service.model.CustomUserDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    // Custom claim keys
    private static final String CLAIM_USER_ID = "userId";
    private static final String CLAIM_EMAIL = "email";
    private static final String CLAIM_NAME = "name";
    private static final String CLAIM_ROLE = "role";

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long jwtExpiration;

    /**
     * Extracts the userId from the JWT token's custom "userId" claim
     * 
     * @param token the JWT token
     * @return the userId stored in the token
     */
    public Long extractUserId(String token) {
        return extractClaim(token, claims -> claims.get(CLAIM_USER_ID, Long.class));
    }

    /**
     * Extracts the email from the JWT token's custom "email" claim
     * 
     * @param token the JWT token
     * @return the email address stored in the token
     */
    public String extractEmail(String token) {
        return extractClaim(token, claims -> claims.get(CLAIM_EMAIL, String.class));
    }

    /**
     * Extracts the name from the JWT token's custom "name" claim
     * 
     * @param token the JWT token
     * @return the name stored in the token
     */
    public String extractName(String token) {
        return extractClaim(token, claims -> claims.get(CLAIM_NAME, String.class));
    }

    public long getJwtExpiration() {
        return jwtExpiration;
    }

    /**
     * Extracts the role from the JWT token's custom "role" claim
     * 
     * @param token the JWT token
     * @return the role stored in the token
     */
    public String extractRole(String token) {
        return extractClaim(token, claims -> claims.get(CLAIM_ROLE, String.class));
    }

    /**
     * Extracts a specific claim from the JWT token
     * 
     * @param token          the JWT token
     * @param claimsResolver function to extract the desired claim
     * @return the extracted claim value
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Generates a JWT token for the given user with userId, email, name, and role
     * as custom claims
     * 
     * @param userDetails the custom user details
     * @return the generated JWT token
     */
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();

        if (userDetails instanceof CustomUserDetails) {
            CustomUserDetails customUserDetails = (CustomUserDetails) userDetails;
            claims.put(CLAIM_USER_ID, customUserDetails.getId());
            claims.put(CLAIM_EMAIL, customUserDetails.getEmail());
            claims.put(CLAIM_NAME, customUserDetails.getName());
            claims.put(CLAIM_ROLE, customUserDetails.getRole());
        } else {
            claims.put(CLAIM_EMAIL, userDetails.getUsername());
            claims.put(CLAIM_ROLE, userDetails.getAuthorities().iterator().next().getAuthority());
        }

        return generateToken(claims, userDetails);
    }

    /**
     * Generates a JWT token with custom claims
     * 
     * Claims structure:
     * {
     * "userId": 1, ← Custom claim for user ID
     * "email": "user@example.com", ← Custom claim for email
     * "name": "John Doe", ← Custom claim for name
     * "role": "User", ← Custom claim for role
     * "iat": 1701680000, ← Issued at timestamp
     * "exp": 1701766400 ← Expiration timestamp
     * }
     * 
     * @param extraClaims additional claims to include
     * @param userDetails the user details
     * @return the generated JWT token
     */
    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        return Jwts.builder()
                .claims(extraClaims)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(getSigningKey())
                .compact();
    }

    /**
     * Validates if the token is valid for the given user
     * Checks: (1) email matches, (2) token not expired
     * 
     * @param token       the JWT token
     * @param userDetails the user details to validate against
     * @return true if token is valid, false otherwise
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String email = extractEmail(token);
        return (email.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    /**
     * Checks if the token has expired
     * 
     * @param token the JWT token
     * @return true if expired, false otherwise
     */
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Extracts the expiration date from the token
     * 
     * @param token the JWT token
     * @return the expiration date
     */
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Extracts all claims from the JWT token
     * 
     * @param token the JWT token
     * @return all claims from the token
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Gets the signing key for JWT operations
     * Decodes the Base64 secret and creates HMAC-SHA key
     * 
     * @return the secret key for signing/verifying tokens
     */
    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
