package com.controleClientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.controleClientes.entities.Cliente;
import com.controleClientes.service.ClienteService;

@RestController
@RequestMapping ("/cliente")
public class ClienteController {

	@Autowired
    private ClienteService clienteService;

    public ClienteController(ClienteService produtoService) {
        this.clienteService = produtoService;
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarClienteId(@PathVariable Long id) {
        Cliente cliente = clienteService.buscarClientesPorId(id);
        if (cliente != null) {
            return ResponseEntity.ok(cliente);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/")
    public ResponseEntity<List<Cliente>> buscarTodosCliente() {
        List<Cliente> produtos = clienteService.buscarTodosClientes();
        return ResponseEntity.ok(produtos);
    }

 
    @PostMapping("/")
    public ResponseEntity<Cliente> salvaProduto(@RequestBody Cliente clientes) {
        Cliente saveClientes = clienteService.salvarClientes(clientes);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveClientes);
    }
    
 
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> alteraProdutos(@PathVariable Long id, @RequestBody Cliente cliente) {
        Cliente atualizaCliente = clienteService.alterarCliente(id, cliente);
        if (atualizaCliente != null) {
            return ResponseEntity.ok(atualizaCliente); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
    
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Cliente> apagaCliente(@PathVariable Long id) {
        boolean apagaCliente = clienteService.apagarCliente(id);
        if (apagaCliente) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
}
