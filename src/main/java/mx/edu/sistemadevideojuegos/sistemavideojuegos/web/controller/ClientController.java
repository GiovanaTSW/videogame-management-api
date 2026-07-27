package mx.edu.sistemadevideojuegos.sistemavideojuegos.web.controller;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Client;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.crud.ClienteCrudRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.persistence.entity.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClienteCrudRepository clienteCrudRepository;

    @GetMapping("/all")
    public List<Cliente> getAll() {
        return (List<Cliente>) clienteCrudRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Cliente> getClient(@PathVariable("id") int clientId) {
        return clienteCrudRepository.findById(clientId);
    }

    @PostMapping("/save")
    public Cliente save(@RequestBody Cliente cliente) {
        return clienteCrudRepository.save(cliente);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") int clientId) {
        clienteCrudRepository.deleteById(clientId);
    }
}