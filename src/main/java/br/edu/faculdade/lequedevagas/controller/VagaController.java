package br.edu.faculdade.lequedevagas.controller;

import br.edu.faculdade.lequedevagas.dto.VagaResponse;
import br.edu.faculdade.lequedevagas.service.VagaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/vagas")
public class VagaController {

    private final VagaService vagaService;

    public VagaController(VagaService vagaService) {
        this.vagaService = vagaService;
    }

    @GetMapping
    public List<VagaResponse> listar() {
        return vagaService.listar();
    }

    @GetMapping("/busca")
    public List<VagaResponse> buscar(@RequestParam(required = false) String area,
            @RequestParam(required = false) String senioridade,
            @RequestParam(required = false) Boolean aceitaIniciante,
            @RequestParam(required = false) String empresa,
            @RequestParam(required = false) String tecnologia) {
        return vagaService.buscar(area, senioridade, aceitaIniciante, empresa, tecnologia);
    }

    @GetMapping("/{id}")
    public List<VagaResponse> buscarPorId(@PathVariable String id) {
        return vagaService.buscarPorId(id);
    }
}
