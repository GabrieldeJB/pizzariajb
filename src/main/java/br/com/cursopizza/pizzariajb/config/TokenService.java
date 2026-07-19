package br.com.cursopizza.pizzariajb.config;

import br.com.cursopizza.pizzariajb.usuario.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {


    public String criarToken(Usuario usuario){
    try {
        Algorithm algorithm = Algorithm.HMAC256("1234");
        LocalDateTime dataExpiracao = LocalDateTime.now().plusHours(2);

        return JWT.create()
                    .withIssuer("JB pizzaria")
                .withSubject(usuario.getLogin())
                .withExpiresAt(dataExpiracao.toInstant(ZoneOffset.of("-03:00"))) // especificando o fuso horario
                .sign(algorithm);
    } catch (JWTCreationException exception){
        throw new RuntimeException("Erro ao criar token", exception);
    }
    }

    public String buscarUsuarioToken(String token){
        Algorithm algorithm = Algorithm.HMAC256("1234");
        try {
        return JWT.require(algorithm)
                .withIssuer("JB pizzaria")
                .build()
                .verify(token)
                .getSubject();

        }catch (JWTVerificationException exception){
        throw new RuntimeException("Token incorreto");
            }
    }
}
