package com.tavares.gerenciamentolivros.controllers;

import com.tavares.gerenciamentolivros.models.LivroModels;
import com.tavares.gerenciamentolivros.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService service;

    @PostMapping
    public ResponseEntity<LivroModels> criar(@RequestBody LivroModels livro){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(livro));
    }

    @GetMapping
    public ResponseEntity<List<LivroModels>> listar(){
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroModels> buscar(@PathVariable Long id){
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroModels> atualizar(@PathVariable Long id, @RequestBody LivroModels livro){
        LivroModels atualizado = service.atualizar(id, livro);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
