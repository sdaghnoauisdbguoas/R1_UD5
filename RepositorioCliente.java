package com.example.demo;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface RepositorioCliente extends MongoRepository<Cliente, String> {
    List<Cliente> findByNombre(String nombre);
    List<Cliente> findByApellido(String apellido);
}