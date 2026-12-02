
package br.edu.faculdade.lequedevagas.service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import br.edu.faculdade.lequedevagas.Repository.CandidaturaRepository;
import br.edu.faculdade.lequedevagas.Repository.PessoaRepository;
import br.edu.faculdade.lequedevagas.dto.CandidaturaRequestDTO;
import br.edu.faculdade.lequedevagas.model.Candidatura;
import br.edu.faculdade.lequedevagas.model.Pessoa;

@Service
public class CandidaturaService {

    private final CandidaturaRepository candidaturaRepository;
    private final PessoaRepository pessoaRepository;

    public CandidaturaService(
            CandidaturaRepository candidaturaRepository,
            PessoaRepository pessoaRepository) {
        this.candidaturaRepository = candidaturaRepository;
        this.pessoaRepository = pessoaRepository;
    }

    public List<Candidatura> listarCandidaturas() {
        return candidaturaRepository.findAll();
    }

    @Transactional
    public Candidatura cadastrar(CandidaturaRequestDTO dto) {
        Pessoa pessoa = buscarPessoa(dto.pessoaId());

        validarDuplicidade(dto.pessoaId(), dto.vagaId());

        Candidatura candidatura = new Candidatura(
                pessoa,
                dto.vagaId(),
                "EM_ANALISE",
                LocalDate.now().toString()
        );

        return candidaturaRepository.save(candidatura);
    }

@Transactional
public List<Candidatura> cadastrarLote(List<CandidaturaRequestDTO> lote) {

    Set<String> combinacoes = new HashSet<>();

    // Valida tudo antes de salvar qualquer candidatura.
    for (CandidaturaRequestDTO dto : lote) {
        buscarPessoa(dto.pessoaId());

        String combinacao = dto.pessoaId() + ":" + dto.vagaId();

        if (!combinacoes.add(combinacao)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Candidatura repetida dentro do lote"
            );
        }

        validarDuplicidade(dto.pessoaId(), dto.vagaId());
    }

    List<Candidatura> candidaturas = lote.stream()
        .map(dto -> new Candidatura(
            buscarPessoa(dto.pessoaId()),
            dto.vagaId(),
            "EM_ANALISE",
            LocalDate.now().toString()
        ))
        .toList();

    return candidaturaRepository.saveAll(candidaturas);
}

    private Pessoa buscarPessoa(String pessoaId) {
        return pessoaRepository.findById(pessoaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Pessoa não encontrada: " + pessoaId
                ));
    }

    private void validarDuplicidade(String pessoaId, Long vagaId) {
        if (candidaturaRepository.existsByPessoa_IdAndVagaId(
                pessoaId, vagaId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Esta pessoa já possui candidatura para esta vaga"
            );
        }
    }
}
