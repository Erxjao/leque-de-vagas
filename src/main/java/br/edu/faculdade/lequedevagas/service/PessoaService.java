
package br.edu.faculdade.lequedevagas.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import br.edu.faculdade.lequedevagas.Repository.PessoaRepository;
import br.edu.faculdade.lequedevagas.Repository.CandidaturaRepository;
import br.edu.faculdade.lequedevagas.dto.PessoaRequestDTO;
import br.edu.faculdade.lequedevagas.dto.PessoaResponseDTO;
import br.edu.faculdade.lequedevagas.model.Pessoa;

@Service
public class PessoaService {

    private final PessoaRepository pessoaRepository;

    private final CandidaturaRepository candidaturas;
    public PessoaService(PessoaRepository pessoaRepository, CandidaturaRepository candidaturas) {
        this.pessoaRepository = pessoaRepository; this.candidaturas = candidaturas;
    }

    private PessoaResponseDTO converterParaDTO(Pessoa pessoa) {
        return new PessoaResponseDTO(
                pessoa.getId(),
                pessoa.getNome(),
                pessoa.getEmail(),
                pessoa.getArea(),
                pessoa.getSenioridade()
        );
    }

    public List<PessoaResponseDTO> listar() {
        return pessoaRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public PessoaResponseDTO buscarPorId(String id) {
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pessoa não encontrada"
                ));

        return converterParaDTO(pessoa);
    }

    public PessoaResponseDTO cadastrar(PessoaRequestDTO dto) {
        if (pessoaRepository.existsByEmailIgnoreCase(dto.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "E-mail já cadastrado"
            );
        }

        Pessoa pessoa = new Pessoa(
                UUID.randomUUID().toString(),
                dto.nome(),
                dto.email(),
                dto.area(),
                dto.senioridade()
        );

        return converterParaDTO(pessoaRepository.save(pessoa));
    }

    public PessoaResponseDTO atualizar(String id, PessoaRequestDTO dto) {
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pessoa não encontrada"
                ));

        if (pessoaRepository.existsByEmailIgnoreCaseAndIdNot(dto.email(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "E-mail já cadastrado por outra pessoa"
            );
        }

        Pessoa pessoaAtualizada = new Pessoa(
                id,
                dto.nome(),
                dto.email(),
                dto.area(),
                dto.senioridade()
        );

        return converterParaDTO(pessoaRepository.save(pessoaAtualizada));
    }

    @Transactional
    public void excluir(String id) {
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pessoa não encontrada"
                ));

        candidaturas.apagarDaPessoa(id);
        pessoaRepository.delete(pessoa);
    }
}
