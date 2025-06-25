package com.example.especialista.spring.rest.domain.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProdutoModel {

    private Long id;
    private String nome;
    private String descricao;
    private Double preco;
    private Boolean ativo;

    // Construtor, getters e setters podem ser gerados automaticamente pelo Lombok
    // ou manualmente, dependendo da sua preferência.
}
