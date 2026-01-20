package med.voll.krakendevcl.api.infra.security;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;

import med.voll.krakendevcl.api.domain.usuario.Usuario;

/**
 * Servicio encargado de la generación y validación de tokens JWT.
 */
@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    /**
     * Genera un token JWT para un usuario específico.
     * 
     * @param usuario El usuario para el cual se generará el token.
     * @return String El token JWT generado.
     */
    public String generarToken(Usuario usuario) {
        try {
            var algoritmo = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("API Voll.med")
                    .withSubject(usuario.getLogin())
                    .withExpiresAt(fechaExpiracion())
                    .sign(algoritmo);
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Error al generar el token JWT", exception);
        }
    }

    /**
     * Calcula la fecha de expiración del token.
     * 
     * @return Instant La fecha y hora de expiración (2 horas a partir de ahora).
     */
    private Instant fechaExpiracion() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-04:00"));
    }

    /**
     * Valida el token JWT y obtiene el "subject" (nombre de usuario) contenido en
     * él.
     * 
     * @param tokenJWT El token JWT a verificar.
     * @return String El subject extraído del token.
     * @throws RuntimeException Si el token es inválido o ha expirado.
     */
    public String getSubject(String tokenJWT) {
        try {
            var algoritmo = Algorithm.HMAC256(secret);
            return JWT.require(algoritmo)
                    .withIssuer("API Voll.med")
                    .build()
                    .verify(tokenJWT)
                    .getSubject();
        } catch (JWTVerificationException exception) {
            throw new RuntimeException("Token JWT no es válido o expirado", exception);
        }
    }
}
