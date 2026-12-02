package br.edu.faculdade.lequedevagas.dto;
import br.edu.faculdade.lequedevagas.model.Candidatura;
import java.time.LocalDate;
public record CandidaturaResposta(Long id, String pessoaId, String vagaId, LocalDate criadaEm) {
    public static CandidaturaResposta de(Candidatura c) { return new CandidaturaResposta(c.getId(), c.getPessoa().getId(), c.getVaga().getId(), c.getCriadaEm()); }
}
