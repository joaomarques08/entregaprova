package br.com.manutencao.service;

import br.com.manutencao.dto.ChamadoRequest;
import br.com.manutencao.dto.ChamadoResponse;
import br.com.manutencao.entity.Categoria;
import br.com.manutencao.entity.Chamado;
import br.com.manutencao.entity.Status;
import br.com.manutencao.repository.CategoriaRepository;
import br.com.manutencao.repository.ChamadoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {
    private final ChamadoRepository repository;
    private final CategoriaRepository categoriaRepository;

    public ChamadoService(ChamadoRepository repository, CategoriaRepository categoriaRepository) {
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public ChamadoResponse cadastrar(ChamadoRequest dados) {
        Categoria categoria = categoriaRepository.findById(dados.categoriaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria nao encontrada"));
        Chamado chamado = new Chamado(dados.titulo(), dados.descricao(), dados.local(),
                dados.prioridade(), Status.ABERTO, LocalDateTime.now().withNano(0), categoria);
        return new ChamadoResponse(repository.save(chamado));
    }

    @Transactional(readOnly = true)
    public List<ChamadoResponse> listar() {
        return repository.findAll().stream().map(ChamadoResponse::new).toList();
    }
}
