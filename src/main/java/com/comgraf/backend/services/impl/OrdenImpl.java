package com.comgraf.backend.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.comgraf.backend.models.entities.Orden;
import com.comgraf.backend.repositories.OrdenRepository;
import com.comgraf.backend.services.OrdenService;

@Service
public class OrdenImpl implements OrdenService {

    OrdenRepository ordenRepository;

    public OrdenImpl(OrdenRepository ordenRepository) {
        this.ordenRepository = ordenRepository;
    }

    @Override
    @Transactional
    public Orden crearOrden(Orden orden) {
        return this.ordenRepository.save(orden);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Orden> listarOrdenes() {
        return (List<Orden>) this.ordenRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Orden> buscarOrden(int id) {
        return this.ordenRepository.findById(id);
    }

}
