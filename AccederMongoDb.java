package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List;

@SpringBootApplication
public class AccederMongoDb implements CommandLineRunner {

	@Autowired
    private final RepositorioCliente repositorio;

    
    public AccederMongoDb(RepositorioCliente repositorio) {
    	this.repositorio = repositorio;
    }
    
    

    @Override
    public void run(String... args) {
    	
    	
        // limpiamos la coleccion al principio segun el tutorial
       // repositorio.deleteAll();

        
        
        // Insertamos algunos clientes
       // repositorio.save(new Cliente("Juan", "Pérez"));
       // repositorio.save(new Cliente("María", "Gómez"));
        
        

        System.out.println("Todos los clientes:");
        repositorio.findAll().forEach(System.out::println);

        
        
        // Buscamos por nombre
        List<Cliente> juanes = repositorio.findByNombre("Juan");
        System.out.println("Clientes llamados Juan:");
        juanes.forEach(System.out::println);

        
        
        // y despues buscamos por apellido
        List<Cliente> gomez = repositorio.findByApellido("Gómez");
        System.out.println("Clientes con apellido Gómez:");
        gomez.forEach(System.out::println);
    }
}
