package com.empresas.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresas.empresa.model.Articulo;

public interface ArticuloRepository extends JpaRepository<Articulo, Long> {
}
