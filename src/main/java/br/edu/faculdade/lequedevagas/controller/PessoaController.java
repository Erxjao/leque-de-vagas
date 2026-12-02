
package br.edu.faculdade.lequedevagas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.edu.faculdade.lequedevagas.dto.PessoaRequestDTO;
import br.edu.faculdade.lequedevagas.dto.PessoaResponseDTO;
import br.edu.faculdade.lequedevagas.service.PessoaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }

    @GetMapping
    public List<PessoaResponseDTO> listar() {
        return pessoaService.listar();
    }

    @GetMapping("/{id}")
    public PessoaResponseDTO buscarPorId(@PathVariable String id) {
        return pessoaService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PessoaResponseDTO cadastrar(@Valid @RequestBody PessoaRequestDTO dto) {
        return pessoaService.cadastrar(dto);
    }

    @PutMapping("/{id}")
    public PessoaResponseDTO atualizar(
            @PathVariable String id,
            @Valid @RequestBody PessoaRequestDTO dto) {
        return pessoaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable String id) {
        pessoaService.excluir(id);
    }
}
