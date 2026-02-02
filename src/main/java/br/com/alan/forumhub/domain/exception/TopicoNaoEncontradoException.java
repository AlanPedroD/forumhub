package br.com.alan.forumhub.domain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class TopicoNaoEncontradoException extends RuntimeException {

    public TopicoNaoEncontradoException(Long id) {
        super("Tópico com id " + id + " não encontrado");
    }
}
