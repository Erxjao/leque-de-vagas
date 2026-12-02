package br.edu.faculdade.lequedevagas.controller;
import br.edu.faculdade.lequedevagas.dto.*;
import br.edu.faculdade.lequedevagas.service.CandidaturaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/pessoas/{pessoaId}/candidaturas")
public class CandidaturaController {
    private final CandidaturaService service;
    public CandidaturaController(CandidaturaService service) { this.service=service; }
    @GetMapping public List<CandidaturaResposta> listar(@PathVariable String pessoaId) { return service.listar(pessoaId); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public CandidaturaResposta criar(@PathVariable String pessoaId, @Valid @RequestBody CandidaturaEntrada dados) { return service.criar(pessoaId, dados.vagaId()); }
    @PostMapping("/lote") @ResponseStatus(HttpStatus.CREATED) public List<CandidaturaResposta> lote(@PathVariable String pessoaId, @Valid @RequestBody LoteEntrada dados) { return service.criarLote(pessoaId, dados.vagaIds()); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable String pessoaId, @PathVariable Long id) { service.excluir(pessoaId, id); }
}
