package com.exercicios.exercicio9.controller;

import com.exercicios.exercicio9.entity.Projeto;
import com.exercicios.exercicio9.service.ProjetoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projetos")
public class ProjetoEndpoint {

    private final ProjetoService projetoService;

    public ProjetoEndpoint(ProjetoService projetoService) {
        this.projetoService = projetoService;
    }

    @GetMapping
    public ResponseEntity<List<Projeto>> getLivros(){
        return ResponseEntity.ok().body(projetoService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Projeto> getLivroById(@PathVariable Long id){
        return ResponseEntity.ok().body(projetoService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Projeto> createLivro(@RequestBody Projeto livro){
        return ResponseEntity.status(201).body(projetoService.save(livro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivroById(@PathVariable Long id){
        projetoService.deleteById(id);
        return ResponseEntity.status(204).build();
    }
}
