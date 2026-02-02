package br.com.alan.forumhub.dto;

import jakarta.validation.constraints.NotBlank;

public class CadastroTopicoDTO {

    @NotBlank(message = "O título é obrigatório")
    private String titulo;

    @NotBlank(message = "A mensagem é obrigatória")
    private String mensagem;

    @NotBlank(message = "O curso é obrigatório")
    private String curso;

    public String getTitulo() {
        return titulo;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String getCurso() {
        return curso;
    }
}
