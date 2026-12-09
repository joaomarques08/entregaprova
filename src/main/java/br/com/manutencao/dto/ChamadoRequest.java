package br.com.manutencao.dto;

import br.com.manutencao.entity.Prioridade;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChamadoRequest(
        @NotBlank @Size(max = 255) String titulo,
        String descricao,
        @NotBlank @Size(max = 255) String local,
        @NotNull Prioridade prioridade,
        @NotNull Long categoriaId
) {}
