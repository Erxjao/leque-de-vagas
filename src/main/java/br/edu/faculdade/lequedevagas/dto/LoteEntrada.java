package br.edu.faculdade.lequedevagas.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
public record LoteEntrada(@NotEmpty List<@NotBlank String> vagaIds) {}
