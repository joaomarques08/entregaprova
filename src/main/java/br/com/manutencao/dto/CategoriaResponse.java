package br.com.manutencao.dto;

import br.com.manutencao.entity.Categoria;

public record CategoriaResponse(Long id, String nome, String descricao) {
    public CategoriaResponse(Categoria categoria) {
        this(categoria.getId(), categoria.getNome(), categoria.getDescricao());
    }
}
