package br.com.manutencao.controller;

import br.com.manutencao.dto.CategoriaRequest;
import br.com.manutencao.dto.CategoriaResponse;
import br.com.manutencao.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaResponse cadastrar(@Valid @RequestBody CategoriaRequest dados) {
        return service.cadastrar(dados);
    }

    @GetMapping
    public List<CategoriaResponse> listar() {
        return service.listar();
    }
}
