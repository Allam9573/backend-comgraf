package com.comgraf.backend.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.comgraf.backend.models.entities.Cliente;
import com.comgraf.backend.repositories.ClienteRepository;
import com.comgraf.backend.services.ClienteService;

@Service
public class ClienteImpl implements ClienteService {

    ClienteRepository clienteRepository;

    public ClienteImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<Cliente> listarClientes() {
        return (List<Cliente>) this.clienteRepository.findAll();
    }

    @Override
    public Cliente crearCliente(Cliente cliente) {
        return this.clienteRepository.save(cliente);
    }

}
