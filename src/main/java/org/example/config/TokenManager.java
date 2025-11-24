package org.example.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

public class TokenManager {

    // Clave secreta generada de forma segura para el algoritmo HS256.
    // En una aplicación real, esta clave debería cargarse desde una configuración externa segura.
    private static final SecretKey SECRET_KEY = Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS256);
    private static final Duration EXPIRATION_TIME = Duration.ofHours(1);

    /**
     * Emite un nuevo token JWT para un usuario específico.
     * @param userId El ID del usuario que será el "subject" del token.
     * @return El token JWT firmado como una cadena de texto.
     */
    public String issueToken(String userId) {
        Instant now = Instant.now();
        return Jwts.builder()
                .setSubject(userId)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plus(EXPIRATION_TIME)))
                .signWith(SECRET_KEY)
                .compact();
    }

    /**
     * Valida un token JWT, verificando su firma y que el subject coincida con el esperado.
     * @param token El token JWT a validar.
     * @param expectedUserId El ID de usuario que se espera encontrar en el "subject" del token.
     * @return Las claims (cuerpo) del token si es válido.
     * @throws JwtException si el token es inválido, ha expirado o no coincide.
     */
    public Jws<Claims> validateToken(String token, String expectedUserId) throws JwtException {
        Jws<Claims> claims = Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token);
        if (!claims.getBody().getSubject().equals(expectedUserId)) {
            throw new JwtException("El User-Id no coincide con el token.");
        }
        return claims;
    }
}