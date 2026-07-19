package br.com.cursopizza.pizzariajb.usuario;

import br.com.cursopizza.pizzariajb.config.CriptografiaSenha;
import br.com.cursopizza.pizzariajb.pizza.Pizza;
import br.com.cursopizza.pizzariajb.pizza.PizzaDTO;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service

public class UserService implements UserDetailsService {
    private final UserRepository repository;

    private final ModelMapper modelMapper;

    public UserService(UserRepository repository, ModelMapper modelMapper) {
        this.repository = repository;
        this.modelMapper = modelMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        return repository.findByLogin(login);
    }

    public DadosUsuarioCadastro criarUsuario(DadosUsuarioCadastro dto) {
        Usuario usuario = modelMapper.map(dto, Usuario.class);

        //criptografando senha
        String senhaCriptografa = CriptografiaSenha.criptografia(usuario.getPassword());
        usuario.setPassword(senhaCriptografa);

        repository.save(usuario);
        return modelMapper.map(usuario, DadosUsuarioCadastro.class);

    }


}
