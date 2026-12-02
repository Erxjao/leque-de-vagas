package br.edu.faculdade.lequedevagas.service;
import br.edu.faculdade.lequedevagas.Repository.*;
import br.edu.faculdade.lequedevagas.dto.CandidaturaResposta;
import br.edu.faculdade.lequedevagas.exception.ApiException;
import br.edu.faculdade.lequedevagas.model.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service
public class CandidaturaService {
    private final CandidaturaRepository candidaturas;
    private final PessoaRepository pessoas;
    private final VagaRepository vagas;
    public CandidaturaService(CandidaturaRepository candidaturas, PessoaRepository pessoas, VagaRepository vagas) {
        this.candidaturas=candidaturas; this.pessoas=pessoas; this.vagas=vagas;
    }
    private Pessoa pessoa(String id) { return pessoas.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Pessoa não encontrada.")); }
    @Transactional(readOnly=true)
    public List<CandidaturaResposta> listar(String pessoaId) {
        pessoa(pessoaId);
        return candidaturas.findByPessoa_Id(pessoaId).stream().map(CandidaturaResposta::de).toList();
    }
    @Transactional
    public CandidaturaResposta criar(String pessoaId, String vagaId) { return criarLote(pessoaId, List.of(vagaId)).get(0); }
    @Transactional
    public List<CandidaturaResposta> criarLote(String pessoaId, List<String> ids) {
        Pessoa p = pessoa(pessoaId);
        if (new HashSet<>(ids).size() != ids.size()) throw new ApiException(HttpStatus.CONFLICT, "Vaga repetida no lote.");
        List<Vaga> encontradas = new ArrayList<>();
        for (String id : ids) {
            encontradas.add(vagas.findById(id).orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "Vaga não encontrada: " + id)));
            if (candidaturas.existsByPessoa_IdAndVaga_Id(pessoaId, id)) throw new ApiException(HttpStatus.CONFLICT, "Candidatura já existe para esta vaga.");
        }
        return encontradas.stream().map(v -> CandidaturaResposta.de(candidaturas.save(new Candidatura(p, v)))).toList();
    }
    @Transactional
    public void excluir(String pessoaId, Long id) {
        pessoa(pessoaId);
        Candidatura c = candidaturas.findByIdAndPessoa_Id(id, pessoaId).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Candidatura não encontrada."));
        candidaturas.delete(c);
    }
}
