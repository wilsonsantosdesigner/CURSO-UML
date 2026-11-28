package com.cursouml.service;

import com.cursouml.exception.ObjectNotFoundException;
import com.cursouml.model.Pedido;
import com.cursouml.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repository;

    public List<Pedido> findAll(){
        return repository.findAll();
    }

    public Pedido findById(Long id){
        var pedido = repository.findById(id);
        if(pedido.isEmpty()){
            throw new ObjectNotFoundException("Objeto não encontrado, ID:"+ id +". Tipo Classe: "+ Pedido.class.getName());
        }

        return pedido.get();
    }

    public Pedido create(Pedido pedido
    ){
        return repository.save(pedido);
    }

    public Pedido update(Pedido pedido){
        return repository.save(pedido);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

}
