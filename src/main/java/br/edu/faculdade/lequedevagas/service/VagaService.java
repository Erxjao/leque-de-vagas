package br.edu.faculdade.lequedevagas.service;

import br.edu.faculdade.lequedevagas.Repository.VagaRepository;
import br.edu.faculdade.lequedevagas.dto.VagaResponse;
import br.edu.faculdade.lequedevagas.model.Vaga;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VagaService {

    private final VagaRepository vagaRepository;

    public VagaService(VagaRepository vagaRepository) {
        this.vagaRepository = vagaRepository;
    }

    public List<VagaResponse> listar() {
        return vagaRepository.findAll().stream()
                .map(VagaResponse::from)
                .toList();
    }

    public List<VagaResponse> buscarPorId(String id) {
        return vagaRepository.findById(id).stream()
                .map(VagaResponse::from)
                .toList();
    }
}
