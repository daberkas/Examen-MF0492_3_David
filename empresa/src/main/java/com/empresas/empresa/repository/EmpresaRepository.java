package com.empresas.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresas.empresa.model.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}




