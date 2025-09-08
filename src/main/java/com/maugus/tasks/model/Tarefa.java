package com.maugus.tasks.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
public class Tarefa {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nome;

    private LocalDate dataEntrega; // ISO: yyyy-MM-dd

    @NotBlank
    private String responsavel;

    // Constructors
    public Tarefa() {}

    public Tarefa(String nome, LocalDate dataEntrega, String responsavel) {
        this.nome = nome;
        this.dataEntrega = dataEntrega;
        this.responsavel = responsavel;
    }

    // Getters and Setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getNome() { 
        return nome; 
    }
    
    public void setNome(String nome) { 
        this.nome = nome; 
    }
    
    public LocalDate getDataEntrega() { 
        return dataEntrega; 
    }
    
    public void setDataEntrega(LocalDate dataEntrega) { 
        this.dataEntrega = dataEntrega; 
    }
    
    public String getResponsavel() { 
        return responsavel; 
    }
    
    public void setResponsavel(String responsavel) { 
        this.responsavel = responsavel; 
    }
}