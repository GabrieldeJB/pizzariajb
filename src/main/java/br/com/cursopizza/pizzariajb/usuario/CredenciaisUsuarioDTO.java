package br.com.cursopizza.pizzariajb.usuario;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class CredenciaisUsuarioDTO {
        private String login;
        private String password;

}
