package br.edu.faculdade.lequedevagas.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

public record CandidaturaLoteRequestDTO(
    @NotEmpty(message = "O lote não pode estar vazio")
    List<@Valid CandidaturaRequestDTO> candidaturas
) {}
