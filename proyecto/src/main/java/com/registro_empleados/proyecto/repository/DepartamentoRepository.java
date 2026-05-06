package com.registro_empleados.proyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.registro_empleados.proyecto.model.copy.Departamento;

public interface DepartamentoRepository  extends JpaRepository<Departamento, Long>{
}
