package br.com.manutencao.dto;

import br.com.manutencao.entity.Chamado;
import br.com.manutencao.entity.Prioridade;
import br.com.manutencao.entity.Status;
import java.time.LocalDateTime;

public record ChamadoResponse(Long id, String titulo, String descricao, String local,
                              Prioridade prioridade, Status status, LocalDateTime dataAbertura,
                              CategoriaResumo categoria) {
    public ChamadoResponse(Chamado chamado) {
        this(chamado.getId(), chamado.getTitulo(), chamado.getDescricao(), chamado.getLocal(),
                chamado.getPrioridade(), chamado.getStatus(), chamado.getDataAbertura(),
                new CategoriaResumo(chamado.getCategoria().getId(), chamado.getCategoria().getNome()));
    }
}
