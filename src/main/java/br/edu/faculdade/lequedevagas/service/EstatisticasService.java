package br.edu.faculdade.lequedevagas.service;
import br.edu.faculdade.lequedevagas.Repository.VagaRepository;
import br.edu.faculdade.lequedevagas.dto.Contagem;
import br.edu.faculdade.lequedevagas.model.Estatisticas;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
@Service
public class EstatisticasService {
    private final VagaRepository vagas;
    public EstatisticasService(VagaRepository vagas) { this.vagas = vagas; }
    @Transactional(readOnly = true)
    public Estatisticas calcular() {
        return new Estatisticas(vagas.count(), vagas.countByAceitaInicianteTrue(), mapa(vagas.contarPorArea()),
                mapa(vagas.contarPorSenioridade()), mapa(vagas.contarPorEmpresa()));
    }
    private Map<String, Long> mapa(List<Contagem> contagens) {
        Map<String, Long> resultado = new LinkedHashMap<>();
        contagens.forEach(c -> resultado.put(c.chave(), c.total()));
        return resultado;
    }
}
