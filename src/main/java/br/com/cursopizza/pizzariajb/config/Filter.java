package br.com.cursopizza.pizzariajb.config;

import br.com.cursopizza.pizzariajb.usuario.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class Filter extends OncePerRequestFilter {


    private final TokenService tokenService;
    private final UserRepository userRepository;

    public Filter(TokenService tokenService, UserRepository userRepository) {
        this.tokenService = tokenService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = buscarToken(request);

        if (token != null){
            var usuarioLogin = tokenService.buscarUsuarioToken(token);
            var usuario = userRepository.findByLogin(usuarioLogin);

            var autenticador = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());

            SecurityContextHolder.getContext().setAuthentication(autenticador);
        }


        filterChain.doFilter(request, response);

    }

    private String buscarToken(HttpServletRequest request){
        var authorization = request.getHeader("Authorization");
        if (authorization != null){
            return authorization.replace("Bearer ", "");

        }
        return null;
    }
}
