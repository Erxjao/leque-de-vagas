package br.edu.faculdade.lequedevagas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record VagaEntrada(
        @NotBlank @Size(max = 255) String titulo,
        @NotBlank @Size(max = 2000) String descricao,
        @NotBlank @Size(max = 100) String area,
        @NotBlank @Size(max = 100) String senioridade,
        @NotBlank @Size(max = 255) String local,
        @NotNull Boolean aceitaIniciante,
        @NotBlank @Size(max = 255) String empresaSlug,
        @Size(max = 30) List<@NotBlank @Size(max = 100) String> tecnologias
) {
    public VagaEntrada { if (tecnologias == null) tecnologias = List.of(); }
}
