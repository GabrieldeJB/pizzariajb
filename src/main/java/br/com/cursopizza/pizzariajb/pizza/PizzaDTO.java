package br.com.cursopizza.pizzariajb.pizza;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PizzaDTO {

    private Long id;
    @NotBlank //nao envia a requisicao nula
    private String nome;
    @Positive //Nao permite numeros negativos
    private double preco;
    private boolean disponivel;
    private Tamanho tamanho;
    private Sabor sabor;
    private Categoria categoria;

}
