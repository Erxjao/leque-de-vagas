package br.edu.faculdade.lequedevagas.service;

import br.edu.faculdade.lequedevagas.Repository.EmpresaRepository;
import br.edu.faculdade.lequedevagas.Repository.VagaRepository;
import br.edu.faculdade.lequedevagas.dto.EmpresaRequest;
import br.edu.faculdade.lequedevagas.dto.EmpresaResponse;
import br.edu.faculdade.lequedevagas.dto.VagaResponse;
import br.edu.faculdade.lequedevagas.exception.ApiException;
import br.edu.faculdade.lequedevagas.model.Empresa;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmpresaService {
    private final EmpresaRepository empresaRepository;
    private final VagaRepository vagaRepository;

    public EmpresaService(EmpresaRepository empresaRepository, VagaRepository vagaRepository) {
        this.empresaRepository = empresaRepository;
        this.vagaRepository = vagaRepository;
    }

    @Transactional(readOnly = true)
    public List<EmpresaResponse> listar(String nome) {
        List<Empresa> empresas = nome == null || nome.isBlank()
                ? empresaRepository.findAll()
                : empresaRepository.findByNomeContainingIgnoreCase(nome.trim());
        return empresas.stream().map(EmpresaResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public EmpresaResponse buscarPorSlug(String slug) {
        return EmpresaResponse.from(encontrarPorSlug(slug));
    }

    @Transactional
    public EmpresaResponse criar(EmpresaRequest request) {
        if (empresaRepository.findBySlug(request.slug()).isPresent()) {
            throw new ApiException(HttpStatus.CONFLICT, "Já existe uma empresa com este slug.");
        }
        Empresa empresa = new Empresa(request.nome(), request.slug(), request.site(), request.descricao());
        return EmpresaResponse.from(empresaRepository.save(empresa));
    }

    @Transactional
    public EmpresaResponse atualizar(String slug, EmpresaRequest request) {
        Empresa empresa = encontrarPorSlug(slug);
        empresaRepository.findBySlug(request.slug())
                .filter(outra -> !outra.getId().equals(empresa.getId()))
                .ifPresent(outra -> {
                    throw new ApiException(HttpStatus.CONFLICT, "Já existe uma empresa com este slug.");
                });
        empresa.atualizar(request.nome(), request.slug(), request.site(), request.descricao());
        return EmpresaResponse.from(empresaRepository.save(empresa));
    }

    @Transactional
    public void excluir(String slug) {
        Empresa empresa = encontrarPorSlug(slug);
        if (vagaRepository.existsByEmpresa_Id(empresa.getId())) {
            throw new ApiException(HttpStatus.CONFLICT, "Não é possível excluir uma empresa que possui vagas.");
        }
        empresaRepository.delete(empresa);
    }

    @Transactional(readOnly = true)
    public List<VagaResponse> listarVagas(String slug) {
        Empresa empresa = encontrarPorSlug(slug);
        return vagaRepository.findByEmpresa_Id(empresa.getId()).stream()
                .map(VagaResponse::from)
                .toList();
    }

    private Empresa encontrarPorSlug(String slug) {
        return empresaRepository.findBySlug(slug)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Empresa não encontrada."));
    }
}
