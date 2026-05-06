package com.registro_empleados.proyecto.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.registro_empleados.proyecto.model.copy.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long>{
	List<Empleado> findByDepartamentoId(Long departamentoID);
}
