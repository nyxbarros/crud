package com.example.crud.service;

import com.example.crud.model.Categoria;
import com.example.crud.repository.ProdutoCategoriaRepository;
import org.springframework.stereotype.Service;

@Service
public class ProdutoCategoriaService {
    private final ProdutoCategoriaRepository produtoCategoriaRepository;

    public ProdutoCategoriaService(ProdutoCategoriaRepository produtoCategoriaRepository) {
        this.produtoCategoriaRepository = produtoCategoriaRepository;
    }

    public void salvar(Categoria categoria) {
        if(categoria.getNome() == null || categoria.getNome().isBlank()) {
            throw new RuntimeException("O nome do produto é obrigatório.");
        }
        produtoCategoriaRepository.save(categoria);
    }
}
