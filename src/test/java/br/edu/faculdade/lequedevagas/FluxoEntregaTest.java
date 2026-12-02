package br.edu.faculdade.lequedevagas;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc @Transactional
class FluxoEntregaTest {
    @Autowired MockMvc mvc;
    @Test void paginacaoEOrdenacaoInvalida() throws Exception {
        mvc.perform(get("/vagas").param("size","1000")).andExpect(status().isOk()).andExpect(jsonPath("$.tamanho").value(20));
        mvc.perform(get("/vagas").param("sort","salario")).andExpect(status().isBadRequest());
    }
    @Test void candidaturaLoteComErroNaoGrava() throws Exception {
        mvc.perform(post("/pessoas/1/candidaturas/lote").contentType(APPLICATION_JSON).content("{\"vagaIds\":[\"1\",\"inexistente\"]}"))
                .andExpect(status().isBadRequest());
        mvc.perform(get("/pessoas/1/candidaturas")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(0));
        mvc.perform(post("/pessoas/1/candidaturas").contentType(APPLICATION_JSON).content("{\"vagaId\":\"1\"}"))
                .andExpect(status().isCreated());
        mvc.perform(post("/pessoas/1/candidaturas").contentType(APPLICATION_JSON).content("{\"vagaId\":\"1\"}"))
                .andExpect(status().isConflict());
        mvc.perform(delete("/vagas/1")).andExpect(status().isConflict());
        mvc.perform(delete("/pessoas/1")).andExpect(status().isNoContent());
        mvc.perform(get("/pessoas/1/candidaturas")).andExpect(status().isNotFound());
    }
    @Test void cadastroAlteracaoEExclusaoDeVaga() throws Exception {
        String vaga="""
            {"titulo":"Dev","descricao":"API","area":"Back-end","senioridade":"Júnior","local":"Remoto","aceitaIniciante":true,"empresaSlug":"webtech","tecnologias":["Java"]}
            """;
        String json=mvc.perform(post("/vagas").contentType(APPLICATION_JSON).content(vaga)).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        String id=new tools.jackson.databind.ObjectMapper().readTree(json).get("id").asString();
        mvc.perform(put("/vagas/"+id).contentType(APPLICATION_JSON).content(vaga)).andExpect(status().isOk()).andExpect(jsonPath("$.tecnologias[0]").value("Java"));
        mvc.perform(delete("/vagas/"+id)).andExpect(status().isNoContent());
        mvc.perform(get("/vagas/"+id)).andExpect(status().isNotFound());
    }
}
