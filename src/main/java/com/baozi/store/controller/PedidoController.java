package com.baozi.store.controller;
import com.baozi.store.model.Pedido;
import com.baozi.store.repository.PedidoRepository;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/pedidos")
public class PedidoController {
private final PedidoRepository repository;
public PedidoController(PedidoRepository repository){this.repository=repository;}
@PostMapping public Pedido save(@RequestBody Pedido e){return repository.save(e);}
@GetMapping public List<Pedido> list(){return repository.findAll();}
@GetMapping("/{id}") public Pedido get(@PathVariable Long id){return repository.findById(id).orElse(null);}
@DeleteMapping("/{id}") public void delete(@PathVariable Long id){repository.deleteById(id);}
}