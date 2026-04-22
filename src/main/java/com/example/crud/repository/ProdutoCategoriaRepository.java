package com.example.crud.repository;

import com.example.crud.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoCategoriaRepository extends JpaRepository<Categoria, Integer> {

}
