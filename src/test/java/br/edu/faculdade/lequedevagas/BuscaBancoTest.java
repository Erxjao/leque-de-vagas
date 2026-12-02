package br.edu.faculdade.lequedevagas;

import br.edu.faculdade.lequedevagas.Repository.EmpresaRepository;
import br.edu.faculdade.lequedevagas.Repository.TecnologiaRepository;
import br.edu.faculdade.lequedevagas.Repository.VagaRepository;
import br.edu.faculdade.lequedevagas.model.Empresa;
import br.edu.faculdade.lequedevagas.model.Tecnologia;
import br.edu.faculdade.lequedevagas.model.Vaga;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class BuscaBancoTest {
    @Autowired MockMvc mvc;
    @Autowired EmpresaRepository empresas;
    @Autowired TecnologiaRepository tecnologias;
    @Autowired VagaRepository vagas;

    @Test
    void filtraNoBancoEContaMesmoQuandoVagaNaoTemTecnologia() throws Exception {
        Empresa empresa = empresas.save(new Empresa("Teste", "teste-busca", "https://teste.com", "Teste"));
        Tecnologia react = tecnologias.save(new Tecnologia("ReactTeste"));
        Tecnologia java = tecnologias.save(new Tecnologia("JavaTeste"));
        Vaga comTecnologia = new Vaga("busca-a", "A", "Descrição", "Dados", "Júnior", "Remoto", true, empresa);
        comTecnologia.getTecnologias().add(react);
        comTecnologia.getTecnologias().add(java);
        vagas.save(comTecnologia);
        vagas.saveAndFlush(new Vaga("busca-b", "B", "Descrição", "Dados", "Pleno", "Remoto", false, empresa));
        mvc.perform(get("/vagas/busca").param("empresa", "teste-busca"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(2));
        mvc.perform(get("/vagas/busca").param("empresa", "teste-busca").param("area", "dados")
                        .param("senioridade", "júnior").param("aceitaIniciante", "true").param("tecnologia", "reactteste"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].tecnologias.length()").value(2));
        mvc.perform(get("/vagas/busca")) .andExpect(status().isOk());
        mvc.perform(get("/estatisticas")) .andExpect(status().isOk())
                .andExpect(jsonPath("$.porEmpresa['teste-busca']").value(2));
    }
}
