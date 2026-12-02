package br.edu.faculdade.lequedevagas.service;

import br.edu.faculdade.lequedevagas.Repository.*;
import br.edu.faculdade.lequedevagas.dto.*;
import br.edu.faculdade.lequedevagas.exception.ApiException;
import br.edu.faculdade.lequedevagas.model.*;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class VagaService {
    private final VagaRepository vagas;
    private final EmpresaRepository empresas;
    private final TecnologiaRepository tecnologias;
    private final CandidaturaRepository candidaturas;
    public VagaService(VagaRepository vagas, EmpresaRepository empresas, TecnologiaRepository tecnologias, CandidaturaRepository candidaturas) {
        this.vagas = vagas; this.empresas = empresas; this.tecnologias = tecnologias; this.candidaturas = candidaturas;
    }
    @Transactional(readOnly = true)
    public PaginaResposta<VagaResponse> listar(Pageable pageable) {
        var p = vagas.findAll(pageable).map(VagaResponse::from);
        return new PaginaResposta<>(p.getContent(), p.getTotalElements(), p.getTotalPages(), p.getNumber(), p.getSize());
    }
    @Transactional(readOnly = true)
    public VagaResponse buscarPorId(String id) { return VagaResponse.from(encontrar(id)); }
    @Transactional(readOnly = true)
    public List<VagaResponse> buscar(String area, String senioridade, Boolean iniciante, String empresa, String tecnologia) {
        return vagas.buscar(area, senioridade, iniciante, empresa, tecnologia).stream().map(VagaResponse::from).toList();
    }
    @Transactional
    public VagaResponse criar(VagaEntrada dados) {
        Empresa empresa = empresa(dados.empresaSlug());
        Vaga vaga = new Vaga(UUID.randomUUID().toString(), dados.titulo(), dados.descricao(), dados.area(), dados.senioridade(), dados.local(), dados.aceitaIniciante(), empresa);
        vaga.getTecnologias().addAll(tecnologias(dados.tecnologias()));
        return VagaResponse.from(vagas.save(vaga));
    }
    @Transactional
    public VagaResponse atualizar(String id, VagaEntrada dados) {
        Vaga vaga = encontrar(id);
        vaga.atualizar(dados.titulo(), dados.descricao(), dados.area(), dados.senioridade(), dados.local(), dados.aceitaIniciante(), empresa(dados.empresaSlug()), tecnologias(dados.tecnologias()));
        return VagaResponse.from(vaga);
    }
    @Transactional
    public void excluir(String id) {
        Vaga vaga = encontrar(id);
        if (candidaturas.existsByVaga_Id(id)) throw new ApiException(HttpStatus.CONFLICT, "A vaga possui candidaturas.");
        vagas.delete(vaga);
    }
    private Vaga encontrar(String id) { return vagas.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Vaga não encontrada.")); }
    private Empresa empresa(String slug) { return empresas.findBySlug(slug).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Empresa não encontrada.")); }
    private Set<Tecnologia> tecnologias(List<String> nomes) {
        Set<Tecnologia> resultado = new HashSet<>();
        for (String nome : nomes) resultado.add(tecnologias.findByNomeIgnoreCase(nome.trim()).orElseGet(() -> tecnologias.save(new Tecnologia(nome.trim()))));
        return resultado;
    }
}
