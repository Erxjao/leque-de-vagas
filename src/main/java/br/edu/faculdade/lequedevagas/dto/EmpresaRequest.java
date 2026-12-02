package br.edu.faculdade.lequedevagas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record EmpresaRequest(@NotBlank String nome,
        @NotBlank @Pattern(regexp = "[a-z0-9]+(?:-[a-z0-9]+)*") String slug,
        @NotBlank @Pattern(regexp = "https?://.+") String site,
        @NotBlank String descricao) {}
