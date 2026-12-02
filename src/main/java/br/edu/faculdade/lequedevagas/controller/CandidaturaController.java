
package br.edu.faculdade.lequedevagas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.edu.faculdade.lequedevagas.dto.CandidaturaLoteRequestDTO;
import br.edu.faculdade.lequedevagas.dto.CandidaturaRequestDTO;
import br.edu.faculdade.lequedevagas.model.Candidatura;
import br.edu.faculdade.lequedevagas.service.CandidaturaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/candidaturas")
public class CandidaturaController {

    private final CandidaturaService candidaturaService;

    public CandidaturaController(CandidaturaService candidaturaService) {
        this.candidaturaService = candidaturaService;
    }

    @GetMapping
    public List<Candidatura> listar() {
        return candidaturaService.listarCandidaturas();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Candidatura cadastrar(
            @Valid @RequestBody CandidaturaRequestDTO dto) {
        return candidaturaService.cadastrar(dto);
    }

    @PostMapping("/lote")
    @ResponseStatus(HttpStatus.CREATED)
    public List<Candidatura> cadastrarLote(
            @Valid @RequestBody CandidaturaLoteRequestDTO dto) {
        return candidaturaService.cadastrarLote(dto.candidaturas());
    }
}
