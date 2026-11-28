package com.cursouml.controller;


import com.cursouml.model.Cliente;
import com.cursouml.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping
    public List<Cliente> findAll() {
        return service.findAll();

    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> findById(@PathVariable Long id){
        Cliente cliente = service.findById(id);

        if (cliente == null) {
            return ResponseEntity.noContent().build(); // Retorna 204
        }
        return ResponseEntity.ok().body(cliente);

    }

    @PostMapping
    public Cliente create(@RequestBody Cliente cliente){
        Cliente novoCliente = service.create(cliente);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoCliente).getBody();

    }

    @PutMapping("/{id}")
    public Cliente update(@RequestBody Cliente cliente, @PathVariable Long id){
        Cliente novoCliente = service.findById(id);
        if (novoCliente == null) {
            ResponseEntity.notFound().build();
        }
        
        novoCliente.setNome(cliente.getNome());
        novoCliente.setEmail(cliente.getEmail());
        novoCliente.setCpfOuCnpj(cliente.getCpfOuCnpj());
        novoCliente.setTipoCliente(cliente.getTipoCliente());
        novoCliente.setEnderecos(cliente.getEnderecos());
        novoCliente.setTelefones(cliente.getTelefones());
        
        return service.update(novoCliente);
        

    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        Cliente cliente = service.findById(id);
        if (cliente == null) {
            ResponseEntity.notFound().build();
        }
        service.delete(id);

    }

}