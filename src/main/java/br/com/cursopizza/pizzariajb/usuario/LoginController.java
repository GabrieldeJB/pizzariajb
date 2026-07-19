package br.com.cursopizza.pizzariajb.usuario;


import br.com.cursopizza.pizzariajb.config.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")

public class LoginController {

    private final AuthenticationManager autenticador;
    private final TokenService tokenService;

    public LoginController(AuthenticationManager autenticador, TokenService tokenService) {
        this.autenticador = autenticador;
        this.tokenService = tokenService;
    }

    @PostMapping
    public ResponseEntity validarCredenciaisUsuario(@RequestBody @Valid CredenciaisUsuarioDTO credenciais){
        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(credenciais.getLogin(), credenciais.getPassword());
        Authentication autenticacao = autenticador.authenticate(token);
        return ResponseEntity.ok(tokenService.criarToken((Usuario) autenticacao.getPrincipal()));
    }

}
