package com.controleClientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controleClientes.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{

}
