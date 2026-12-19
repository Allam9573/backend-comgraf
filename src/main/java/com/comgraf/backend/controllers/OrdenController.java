package com.comgraf.backend.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.comgraf.backend.models.entities.Orden;
import com.comgraf.backend.services.impl.OrdenImpl;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(originPatterns = { "http://localhost:5173" })
public class OrdenController {

    private OrdenImpl ordenImpl;

    public OrdenController(OrdenImpl ordenImpl) {
        this.ordenImpl = ordenImpl;
    }

    @PostMapping("")
    public ResponseEntity<?> crearOrden(@RequestBody Orden orden) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ordenImpl.crearOrden(orden));
    }

    @GetMapping("")
    public List<Orden> listarOrdenes() {
        return this.ordenImpl.listarOrdenes();
    }

    @GetMapping("/{id}")
    public Orden buscarOrden(@PathVariable int id) {
        return ordenImpl.buscarOrden(id).orElseThrow();
    }

}
