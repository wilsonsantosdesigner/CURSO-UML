package com.cursouml.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cursouml.exception.ObjectNotFoundException;
import com.cursouml.model.Cliente;
import com.cursouml.repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public List<Cliente> findAll(){
        return repository.findAll();
    }

    public Cliente findById(Long id){
        var Cliente = repository.findById(id);
        if(Cliente.isEmpty()){
            throw new ObjectNotFoundException("Objeto não encontrado, ID:"+ id +". Tipo Classe: "+ Cliente.class.getName());
        }

        return Cliente.get();
    }

    public Cliente create(Cliente categoria){
        return repository.save(categoria);
    }

    public Cliente update(Cliente Cliente){
        return repository.save(Cliente);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

}
