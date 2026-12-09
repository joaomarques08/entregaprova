package br.com.manutencao.service;

import br.com.manutencao.dto.CategoriaRequest;
import br.com.manutencao.dto.CategoriaResponse;
import br.com.manutencao.entity.Categoria;
import br.com.manutencao.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public CategoriaResponse cadastrar(CategoriaRequest dados) {
        Categoria categoria = new Categoria(dados.nome(), dados.descricao());
        return new CategoriaResponse(repository.save(categoria));
    }

    public List<CategoriaResponse> listar() {
        return repository.findAll().stream().map(CategoriaResponse::new).toList();
    }
}
