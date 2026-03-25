package com.tavares.gerenciamentolivros.services;

import com.tavares.gerenciamentolivros.models.LivroModels;
import com.tavares.gerenciamentolivros.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository repository;

    public LivroModels salvar(LivroModels livro){
        return repository.save(livro);
    }

    public List<LivroModels> listarTodos(){
        return repository.findAll();
    }

    public Optional<LivroModels> buscarPorId(Long id){
        return repository.findById(id);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}
