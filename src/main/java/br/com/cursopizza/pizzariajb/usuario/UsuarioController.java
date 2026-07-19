package br.com.cursopizza.pizzariajb.usuario;

import br.com.cursopizza.pizzariajb.pizza.PizzaDTO;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController // Diz ao Spring que o controller e um tipo especifico do rest
@RequestMapping("/usuarios") // faz a requisicao diretamente na classe
//@RequiredArgsConstructor
@SecurityRequirement(name = "bearer-key")
public class UsuarioController {

    private final UserService service;

    public UsuarioController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DadosUsuarioCadastro> cadastrar(@RequestBody @Valid DadosUsuarioCadastro dto, UriComponentsBuilder uriBuilder){
        DadosUsuarioCadastro usuarioDTO = service.criarUsuario(dto);
        URI endereco = uriBuilder.path("/usuarios/{id}").buildAndExpand(usuarioDTO.getId()).toUri();
        return ResponseEntity.created(endereco).body(usuarioDTO);

        /*UriComponentsBuilder é um tipo de classe responsável por criar o endereço dinâmico.
            uriBuilder.path - é o caminho que traz corretamene o ID.
            buildAndExpand - criar e expande o endereço, onde busca o id por getId()
            toUri() - transforma para uma url
        */


    }

}
