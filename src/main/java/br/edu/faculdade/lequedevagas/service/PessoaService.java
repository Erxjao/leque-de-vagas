
package br.edu.faculdade.lequedevagas.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.edu.faculdade.lequedevagas.Repository.PessoaRepository;
import br.edu.faculdade.lequedevagas.dto.PessoaRequestDTO;
import br.edu.faculdade.lequedevagas.dto.PessoaResponseDTO;
import br.edu.faculdade.lequedevagas.model.Pessoa;

@Service
public class PessoaService {

    private final PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    // Converter Pessoa para DTO de resposta
    private PessoaResponseDTO converterParaDTO(Pessoa pessoa) {
        return new PessoaResponseDTO(
                pessoa.id(),
                pessoa.nome(),
                pessoa.email(),
                pessoa.area(),
                pessoa.senioridade()
        );
    }

    // Listar todas as pessoas
    public List<PessoaResponseDTO> listar() {
        return pessoaRepository.todas()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    // Buscar pessoa por ID
    public PessoaResponseDTO buscarPorId(String id) {
        Pessoa pessoa = pessoaRepository.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Pessoa não encontrada"
                ));

        return converterParaDTO(pessoa);
    }

    // Cadastrar pessoa
    public PessoaResponseDTO cadastrar(PessoaRequestDTO dto) {

        if (pessoaRepository.existePorEmail(dto.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Este e-mail já está cadastrado"
            );
        }

        Pessoa pessoa = new Pessoa(
                pessoaRepository.gerarId(),
                dto.nome(),
                dto.email(),
                dto.area(),
                dto.senioridade()
        );

        pessoaRepository.salvar(pessoa);

        return converterParaDTO(pessoa);
    }

    // Atualizar pessoa
    public PessoaResponseDTO atualizar(String id, PessoaRequestDTO dto) {

        if (pessoaRepository.buscarPorId(id).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Pessoa não encontrada"
            );
        }

        if (pessoaRepository.existePorEmailExcetoId(dto.email(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Este e-mail já está cadastrado para outra pessoa"
            );
        }

        Pessoa pessoaAtualizada = new Pessoa(
                id,
                dto.nome(),
                dto.email(),
                dto.area(),
                dto.senioridade()
        );

        pessoaRepository.atualizar(id, pessoaAtualizada);

        return converterParaDTO(pessoaAtualizada);
    }

    // Excluir pessoa
    public void excluir(String id) {

        boolean excluiu = pessoaRepository.excluir(id);

        if (!excluiu) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Pessoa não encontrada"
            );
        }
    }
}