package com.comgraf.backend.services;

import java.util.List;
import java.util.Optional;

import com.comgraf.backend.models.entities.Orden;

public interface OrdenService {

    public Orden crearOrden(Orden orden);

    public List<Orden> listarOrdenes();

    public Optional<Orden> buscarOrden(int id);
}
