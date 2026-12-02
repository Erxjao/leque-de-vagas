package br.edu.faculdade.lequedevagas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record PessoaRequestDTO(

        @NotBlank(message = "O nome é obrigatório")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "Informe um e-mail válido")
        String email,

        @NotBlank(message = "A área é obrigatória")
        String area,

        @NotBlank(message = "A senioridade é obrigatória")
        String senioridade

) {}
