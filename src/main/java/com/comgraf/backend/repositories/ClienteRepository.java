package com.comgraf.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.comgraf.backend.models.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

}
