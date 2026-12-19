package com.comgraf.backend.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.comgraf.backend.models.entities.Cliente;
import com.comgraf.backend.services.impl.ClienteImpl;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    ClienteImpl clienteImpl;

    public ClienteController(ClienteImpl clienteImpl) {
        this.clienteImpl = clienteImpl;
    }

    @GetMapping("")
    public List<Cliente> listarClientes() {
        return this.clienteImpl.listarClientes();
    }

    @PostMapping("")
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return this.clienteImpl.crearCliente(cliente);
    }
}
