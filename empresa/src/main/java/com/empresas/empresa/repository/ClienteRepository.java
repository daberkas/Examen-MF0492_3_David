package com.empresas.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresas.empresa.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}


