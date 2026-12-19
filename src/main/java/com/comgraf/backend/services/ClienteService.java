package com.comgraf.backend.services;

import java.util.List;

import com.comgraf.backend.models.entities.Cliente;

public interface ClienteService {
    
    public List<Cliente> listarClientes();

    public Cliente crearCliente(Cliente cliente);
}
