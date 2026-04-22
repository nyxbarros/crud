package com.example.crud.controller;
import com.example.crud.model.Categoria;
import com.example.crud.model.Produto;
import com.example.crud.repository.ProdutoRepository;
import com.example.crud.repository.ProdutoCategoriaRepository;
import com.example.crud.service.ProdutoCategoriaService;
import com.example.crud.service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/produto/categorias")
public class ProdutoCategoriaController {


    private final ProdutoRepository produtoRepository;
    private final ProdutoService produtoService;
    private final ProdutoCategoriaRepository produtoCategoriaRepository;
    private final ProdutoCategoriaService produtoCategoriaService;

    public ProdutoCategoriaController(ProdutoRepository produtoRepository, ProdutoService produtoService, ProdutoCategoriaRepository produtoCategoriaRepository, ProdutoCategoriaService produtoCategoriaService) {
        this.produtoRepository = produtoRepository;
        this.produtoService = produtoService;
        this.produtoCategoriaRepository = produtoCategoriaRepository;
        this.produtoCategoriaService = produtoCategoriaService;
    }
    @GetMapping("")
    public String litarCategorias(Model model) {
        List<Categoria> categorias = produtoCategoriaRepository.findAll();
        model.addAttribute("categoria", new Produto());
        model.addAttribute("categorias", categorias);
        return "lista_categorias";
    }
    @PostMapping("/salvar")
    public String salvarProduto(@ModelAttribute Categoria categoria) {
    	produtoCategoriaService.salvar(categoria);
        return "redirect:/produto/categorias";
    }
    @GetMapping("/editar/{id}")
    public String editarProduto(@PathVariable Integer id, Model model) {
        Optional<Categoria> categoria = produtoCategoriaRepository.findById(id);
        model.addAttribute("categoria", categoria);
        
        // =====================
        List<Categoria> categorias = new ArrayList<Categoria>();;
        
        for (Categoria c : produtoCategoriaRepository.findAll()) {
			if (c.getId() != id) {
				categorias.add(c);
			}
		}
        
        model.addAttribute("categorias", categorias);
        return "lista_categorias";
    }
    @GetMapping("/deletar/{id}")
    public String deletarProduto(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
    	
    	boolean tem = false;
    	
    	for (Produto p : produtoRepository.findAll()) {
			if ((p.getCategoria() != null) && (p.getCategoria().getId() == id)) {
				tem = true;
			}
		}
    	
    	if (tem) {
    		redirectAttributes.addFlashAttribute("alerta_form_categoria", "A categoria está vinculada a pelo menos um produto, então não pode ser excluida");
    	} else {    		
    		redirectAttributes.addFlashAttribute("alerta_form_categoria", "");
    		produtoCategoriaRepository.deleteById(id);
    	}
        return "redirect:/produto/categorias";
    }
}
