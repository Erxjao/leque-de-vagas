package br.edu.faculdade.lequedevagas.dto;

import java.util.List;

public record VagaSaida(
        Long id,
        String titulo,
        String descricao,
        String area,
        String senioridade,
        String local,
        boolean aceitaIniciante,
        String empresaSlug,
        List<String> tecnologias
) {
}
