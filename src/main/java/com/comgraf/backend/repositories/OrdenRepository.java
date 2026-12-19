package com.comgraf.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.comgraf.backend.models.entities.Orden;

public interface OrdenRepository extends JpaRepository<Orden, Integer> {

}
