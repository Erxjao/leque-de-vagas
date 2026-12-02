package br.edu.faculdade.lequedevagas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CandidaturaRequestDTO(
    @NotBlank(message = "O ID da pessoa é obrigatório")
    String pessoaId,

    @NotNull(message = "O ID da vaga é obrigatório")
    Long vagaId
) {}
