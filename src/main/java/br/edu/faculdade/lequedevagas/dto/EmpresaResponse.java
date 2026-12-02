package br.edu.faculdade.lequedevagas.dto;
import br.edu.faculdade.lequedevagas.model.Empresa;
public record EmpresaResponse(Long id, String nome, String slug, String site, String descricao) {
    public static EmpresaResponse from(Empresa e) { return new EmpresaResponse(e.getId(), e.getNome(), e.getSlug(), e.getSite(), e.getDescricao()); }
}
