package com.baozi.store.controller;
import com.baozi.store.model.Produto;
import com.baozi.store.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/produtos")
public class ProdutoController {
private final ProdutoRepository repository;
public ProdutoController(ProdutoRepository repository){this.repository=repository;}
@PostMapping public Produto save(@RequestBody Produto e){return repository.save(e);}
@GetMapping public List<Produto> list(){return repository.findAll();}
@GetMapping("/{id}") public Produto get(@PathVariable Long id){return repository.findById(id).orElse(null);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){repository.deleteById(id);}
}