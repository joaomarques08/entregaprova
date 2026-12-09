package br.com.manutencao.controller;

import br.com.manutencao.dto.ChamadoRequest;
import br.com.manutencao.dto.ChamadoResponse;
import br.com.manutencao.service.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {
    private final ChamadoService service;

    public ChamadoController(ChamadoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChamadoResponse cadastrar(@Valid @RequestBody ChamadoRequest dados) {
        return service.cadastrar(dados);
    }

    @GetMapping
    public List<ChamadoResponse> listar() {
        return service.listar();
    }
}
