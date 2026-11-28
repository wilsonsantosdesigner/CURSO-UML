package com.cursouml.controller;


import com.cursouml.model.Pedido;
import com.cursouml.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Pedido")
public class PedidoController {

    @Autowired
    private PedidoService service;

    @GetMapping
    public List<Pedido> findAll() {
        return service.findAll();

    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> findById(@PathVariable Long id){
        Pedido Pedido = service.findById(id);

        if (Pedido == null) {
            return ResponseEntity.noContent().build(); // Retorna 204
        }
        return ResponseEntity.ok().body(Pedido);

    }

    @PostMapping
    public Pedido create(@RequestBody Pedido Pedido){
        Pedido novoPedido = service.create(Pedido);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido).getBody();

    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        Pedido Pedido = service.findById(id);
        if (Pedido == null) {
            ResponseEntity.notFound().build();
        }
        service.delete(id);

    }

}