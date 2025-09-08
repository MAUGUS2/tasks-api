package com.maugus.tasks.controller;

import com.maugus.tasks.model.Tarefa;
import com.maugus.tasks.repository.TarefaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin(origins = "*") // For testing purposes
public class TarefaController {
    
    @Autowired
    private TarefaRepository repo;

    // CREATE - POST /tarefas
    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa tarefa) {
        Tarefa salva = repo.save(tarefa);
        return ResponseEntity.created(URI.create("/tarefas/" + salva.getId())).body(salva);
    }

    // READ ALL - GET /tarefas
    @GetMapping
    public List<Tarefa> listar() { 
        return repo.findAll(); 
    }

    // READ ONE - GET /tarefas/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> porId(@PathVariable Long id) {
        Optional<Tarefa> tarefa = repo.findById(id);
        return tarefa.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // UPDATE - PUT /tarefas/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @Valid @RequestBody Tarefa dados) {
        return repo.findById(id).map(existente -> {
            existente.setNome(dados.getNome());
            existente.setDataEntrega(dados.getDataEntrega());
            existente.setResponsavel(dados.getResponsavel());
            Tarefa atualizada = repo.save(existente);
            return ResponseEntity.ok(atualizada);
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE - DELETE /tarefas/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        return repo.findById(id).map(tarefa -> {
            repo.delete(tarefa);
            return ResponseEntity.noContent().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }
}