package com.baozi.store.controller;
import com.baozi.store.model.Cliente;
import com.baozi.store.repository.ClienteRepository;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/clientes")
public class ClienteController {
private final ClienteRepository repository;
public ClienteController(ClienteRepository repository){this.repository=repository;}
@PostMapping public Cliente save(@RequestBody Cliente e){return repository.save(e);}
@GetMapping public List<Cliente> list(){return repository.findAll();}
@GetMapping("/{id}") public Cliente get(@PathVariable Long id){return repository.findById(id).orElse(null);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){repository.deleteById(id);}
}