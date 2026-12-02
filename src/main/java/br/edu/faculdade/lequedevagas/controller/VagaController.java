package br.edu.faculdade.lequedevagas.controller;
import br.edu.faculdade.lequedevagas.dto.*;
import br.edu.faculdade.lequedevagas.service.VagaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/vagas")
public class VagaController {
    private final VagaService service;
    public VagaController(VagaService service) { this.service = service; }
    @GetMapping public PaginaResposta<VagaResponse> listar(@PageableDefault(size = 5, sort = "id") Pageable pageable) { return service.listar(pageable); }
    @GetMapping("/busca") public List<VagaResponse> buscar(@RequestParam(required = false) String area, @RequestParam(required = false) String senioridade, @RequestParam(required = false) Boolean aceitaIniciante, @RequestParam(required = false) String empresa, @RequestParam(required = false) String tecnologia) { return service.buscar(area, senioridade, aceitaIniciante, empresa, tecnologia); }
    @GetMapping("/{id}") public VagaResponse buscarPorId(@PathVariable String id) { return service.buscarPorId(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public VagaResponse criar(@Valid @RequestBody VagaEntrada dados) { return service.criar(dados); }
    @PutMapping("/{id}") public VagaResponse atualizar(@PathVariable String id, @Valid @RequestBody VagaEntrada dados) { return service.atualizar(id, dados); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable String id) { service.excluir(id); }
}
