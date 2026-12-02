package br.edu.faculdade.lequedevagas.dto;
import br.edu.faculdade.lequedevagas.model.Vaga;
import java.util.List;
public record VagaResponse(String id, String titulo, String descricao, String area, String senioridade,
        String local, boolean aceitaIniciante, String empresaSlug, List<String> tecnologias) {
    public static VagaResponse from(Vaga v) {
        return new VagaResponse(v.getId(), v.getTitulo(), v.getDescricao(), v.getArea(), v.getSenioridade(),
                v.getLocal(), v.isAceitaIniciante(), v.getEmpresaSlug(), v.getTecnologias().stream().map(t -> t.getNome()).toList());
    }
}
