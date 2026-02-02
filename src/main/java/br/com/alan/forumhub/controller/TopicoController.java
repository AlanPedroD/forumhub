package br.com.alan.forumhub.controller;

import br.com.alan.forumhub.domain.Topico;
import br.com.alan.forumhub.domain.exception.TopicoNaoEncontradoException;
import br.com.alan.forumhub.dto.AtualizacaoTopicoDTO;
import br.com.alan.forumhub.dto.CadastroTopicoDTO;
import br.com.alan.forumhub.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Topico> cadastrar(
            @RequestBody @Valid CadastroTopicoDTO dados) {

        Topico topico = new Topico(
                dados.getTitulo(),
                dados.getMensagem(),
                dados.getCurso()
        );

        repository.save(topico);

        return ResponseEntity.status(HttpStatus.CREATED).body(topico);
    }






    @GetMapping
    public List<Topico> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Topico detalhar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TopicoNaoEncontradoException(id));
    }


    @PutMapping("/{id}")
    public void atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizacaoTopicoDTO dadosAtualizados) {

        Topico topico = repository.findById(id)
                .orElseThrow(() -> new TopicoNaoEncontradoException(id));

        topico.setTitulo(dadosAtualizados.getTitulo());
        topico.setMensagem(dadosAtualizados.getMensagem());

        repository.save(topico);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        Topico topico = repository.findById(id)
                .orElseThrow(() -> new TopicoNaoEncontradoException(id));

        repository.delete(topico);

        return ResponseEntity.noContent().build();
    }

}
