package br.edu.faculdade.lequedevagas.controller;

import br.edu.faculdade.lequedevagas.dto.EmpresaRequest;
import br.edu.faculdade.lequedevagas.dto.EmpresaResponse;
import br.edu.faculdade.lequedevagas.dto.VagaResponse;
import br.edu.faculdade.lequedevagas.service.EmpresaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/empresas")
public class EmpresaController {
    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    @GetMapping
    public List<EmpresaResponse> listar(@RequestParam(required = false) String nome) {
        return empresaService.listar(nome);
    }

    @GetMapping("/{slug}")
    public EmpresaResponse buscarPorSlug(@PathVariable String slug) {
        return empresaService.buscarPorSlug(slug);
    }

    @GetMapping("/{slug}/vagas")
    public List<VagaResponse> listarVagas(@PathVariable String slug) {
        return empresaService.listarVagas(slug);
    }

    @PostMapping
    public ResponseEntity<EmpresaResponse> criar(@Valid @RequestBody EmpresaRequest request) {
        EmpresaResponse empresa = empresaService.criar(request);
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{slug}")
                .buildAndExpand(empresa.slug())
                .toUri();
        return ResponseEntity.created(location).body(empresa);
    }

    @PutMapping("/{slug}")
    public EmpresaResponse atualizar(
            @PathVariable String slug,
            @Valid @RequestBody EmpresaRequest request
    ) {
        return empresaService.atualizar(slug, request);
    }

    @DeleteMapping("/{slug}")
    public ResponseEntity<Void> excluir(@PathVariable String slug) {
        empresaService.excluir(slug);
        return ResponseEntity.noContent().build();
    }
}
