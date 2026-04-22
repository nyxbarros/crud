package com.example.crud.controller;

import com.example.crud.model.Categoria;
import com.example.crud.model.Produto;
import com.example.crud.repository.ProdutoCategoriaRepository;
import com.example.crud.repository.ProdutoRepository;
import com.example.crud.service.ProdutoCategoriaService;
import com.example.crud.service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/produto")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;
    private final ProdutoService produtoService;
    private final ProdutoCategoriaRepository produtoCategoriaRepository;
    private final ProdutoCategoriaService produtoCategoriaService;

    public ProdutoController(ProdutoRepository produtoRepository, ProdutoService produtoService, ProdutoCategoriaRepository produtoCategoriaRepository, ProdutoCategoriaService produtoCategoriaService) {
        this.produtoRepository = produtoRepository;
        this.produtoService = produtoService;
        this.produtoCategoriaRepository = produtoCategoriaRepository;
        this.produtoCategoriaService = produtoCategoriaService;
    }

    @GetMapping("/formulario")
    public String exibirFormulario(Model model) {
        model.addAttribute("produto", new Produto());
        
        List<Categoria> categorias = produtoCategoriaRepository.findAll();
        model.addAttribute("categorias", categorias);
        
        return "formulario";
    }
    @PostMapping("/salvar")
    public String salvarProduto(@ModelAttribute Produto produto) {
        produtoService.salvar(produto);
        return "redirect:/produto/listar";
    }
    @GetMapping("/listar")
    public String litarProdutos(Model model) {
        List<Produto> produtos = produtoRepository.findAll();
        model.addAttribute("produtos", produtos);
        return "lista";
    }
    @GetMapping("/deletar/{id}")
    public String deletarProduto(@PathVariable Integer id) {
        produtoRepository.deleteById(id);
        return "redirect:/produto/listar";
    }
    @GetMapping("/editar/{id}")
    public String editarProduto(@PathVariable Integer id, Model model) {
        Optional<Produto> produto = produtoRepository.findById(id);
        model.addAttribute("produto", produto);
        
        List<Categoria> categorias = produtoCategoriaRepository.findAll();
        model.addAttribute("categorias", categorias);
        
        return "formulario";
    }
}
