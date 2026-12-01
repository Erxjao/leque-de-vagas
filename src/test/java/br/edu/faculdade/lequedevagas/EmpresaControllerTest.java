package br.edu.faculdade.lequedevagas;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManagerFactory;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EmpresaControllerTest {
    @Autowired
    MockMvc mockMvc;

    @Autowired
    EntityManagerFactory entityManagerFactory;

    @Test
    void listaEmpresasFiltraPorNomeEBuscaPorSlug() throws Exception {
        mockMvc.perform(get("/empresas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(5));

        mockMvc.perform(get("/empresas").param("nome", "web"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].slug").value("webtech"));

        mockMvc.perform(get("/empresas/webtech"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.slug").value("webtech"));

        mockMvc.perform(get("/empresas/nao-existe"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Empresa não encontrada."));
    }

    @Test
    @Transactional
    void criaAtualizaEExcluiEmpresa() throws Exception {
        String empresa = """
                {
                  "nome": "Nova Empresa",
                  "slug": "nova-empresa",
                  "site": "https://nova-empresa.com",
                  "descricao": "Descrição da empresa."
                }
                """;

        mockMvc.perform(post("/empresas").contentType(APPLICATION_JSON).content(empresa))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/empresas/nova-empresa")));

        mockMvc.perform(post("/empresas").contentType(APPLICATION_JSON).content(empresa))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));

        String atualizada = """
                {
                  "nome": "Empresa Atualizada",
                  "slug": "empresa-atualizada",
                  "site": "https://atualizada.com",
                  "descricao": "Descrição atualizada."
                }
                """;
        mockMvc.perform(put("/empresas/nova-empresa").contentType(APPLICATION_JSON).content(atualizada))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Empresa Atualizada"))
                .andExpect(jsonPath("$.slug").value("empresa-atualizada"));

        mockMvc.perform(delete("/empresas/empresa-atualizada"))
                .andExpect(status().isNoContent());
    }

    @Test
    @Transactional
    void impedeExclusaoQuandoEmpresaTemVagasEListaVagasEmDuasConsultas() throws Exception {
        SessionFactory sessionFactory = entityManagerFactory.unwrap(SessionFactory.class);
        sessionFactory.getStatistics().clear();

        mockMvc.perform(get("/empresas/webtech/vagas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].empresaSlug").value("webtech"));

        org.junit.jupiter.api.Assertions.assertEquals(2, sessionFactory.getStatistics().getPrepareStatementCount());

        mockMvc.perform(delete("/empresas/webtech"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value(containsString("possui vagas")));
    }

    @Test
    void rejeitaEmpresaInvalidaComProblemDetails() throws Exception {
        mockMvc.perform(post("/empresas")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "nome": "",
                                  "slug": "Slug Inválido",
                                  "site": "sem-protocolo",
                                  "descricao": ""
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.detail").exists());
    }
}
