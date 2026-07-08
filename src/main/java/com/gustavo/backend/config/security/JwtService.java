package com.gustavo.backend.config.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import com.gustavo.backend.modules.identity.usuario.model.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class JwtService {

    @Value("${security.jwt.secret}")
    private String secretKey;

    @Value("${security.jwt.expiration}")
    private long jwtExpiration;

    public String generarToken(Usuario usuario, List<String> roles) {
        Algorithm algorithm = Algorithm.HMAC256(secretKey);
        return JWT.create()
                .withSubject(usuario.getUsername())
                .withClaim("usuarioId", usuario.getId())
                .withClaim("email", usuario.getEmail())
                .withClaim("empleadoId", usuario.getEmpleadoId())
                .withClaim("roles", roles)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + jwtExpiration))
                .sign(algorithm);
    }

    public String obtenerUsername(String token) {
        return decodificarToken(token).getSubject();
    }

    public List<String> obtenerRoles(String token) {
        return decodificarToken(token).getClaim("roles").asList(String.class);
    }

    public boolean esTokenValido(String token) {
        try {
            DecodedJWT decodedJWT = decodificarToken(token);
            return !decodedJWT.getExpiresAt().before(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    private DecodedJWT decodificarToken(String token) {
        Algorithm algorithm = Algorithm.HMAC256(secretKey);
        JWTVerifier verifier = JWT.require(algorithm).build();
        return verifier.verify(token);
    }
}
