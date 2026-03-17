package com.controleClientes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.controleClientes.entities.Cliente;
import com.controleClientes.repository.ClienteRepository;

@Service
public class ClienteService {

	final private ClienteRepository clienteRepository;

	public ClienteService(ClienteRepository clienteRepository) {
			this.clienteRepository = clienteRepository;
		}

	public List<Cliente> buscarTodosClientes() {
		return clienteRepository.findAll();
	}

	public Cliente buscarClientesPorId(Long id) {
		Optional<Cliente> hospede = clienteRepository.findById(id);
		return hospede.orElse(null);
	}

	public Cliente salvarClientes(Cliente atCliente) {
		return clienteRepository.save(atCliente);
	}

	public Cliente alterarCliente(Long id, Cliente alterarU) {
		Optional<Cliente> existeCliente = clienteRepository.findById(id);
		if (existeCliente.isPresent()) {
			Cliente cliente = existeCliente.get();
			BeanUtils.copyProperties(alterarU, cliente, "id");
			return clienteRepository.save(cliente);
		}
		return null;
	}

	public Boolean apagarCliente(Long id) {
		Optional<Cliente> exeCliente = clienteRepository.findById(id);
		if (exeCliente.isPresent()) {
			clienteRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
