package br.edu.faculdade.lequedevagas.dto;

import java.util.List;

public record PaginaResposta<T>(
        List<T> conteudo,
        long totalElementos,
        int totalPaginas,
        int pagina,
        int tamanho
) {
}
