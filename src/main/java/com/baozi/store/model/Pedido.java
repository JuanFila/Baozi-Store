package com.baozi.store.model;
import jakarta.persistence.*;
@Entity public class Pedido {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
private Long clienteId; private Long produtoId; private Integer quantidade;
public Long getId(){return id;} public void setId(Long id){this.id=id;}
public Long getClienteId(){return clienteId;} public void setClienteId(Long c){this.clienteId=c;}
public Long getProdutoId(){return produtoId;} public void setProdutoId(Long p){this.produtoId=p;}
public Integer getQuantidade(){return quantidade;} public void setQuantidade(Integer q){this.quantidade=q;}
}