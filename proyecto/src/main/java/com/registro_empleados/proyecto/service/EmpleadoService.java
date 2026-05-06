package com.registro_empleados.proyecto.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.registro_empleados.proyecto.exception.RecursoNotFoundException;
import com.registro_empleados.proyecto.model.copy.Departamento;
import com.registro_empleados.proyecto.model.copy.Empleado;
import com.registro_empleados.proyecto.repository.DepartamentoRepository;
import com.registro_empleados.proyecto.repository.EmpleadoRepository;

@Service
public class EmpleadoService {
	
	private final EmpleadoRepository empleadoRepository;
	private final DepartamentoRepository departamentoRepository;
	
	public EmpleadoService(
			EmpleadoRepository empleadoRepository,
			DepartamentoRepository departamentoRepository) {
		
		this.empleadoRepository = empleadoRepository;
		this.departamentoRepository = departamentoRepository;
		
	}
	
	public Page<Empleado> listar(int page, int size){
		
		Pageable pageable = PageRequest.of(page, size);
		
		return empleadoRepository.findAll(pageable);
		
	}
	
	public Empleado obtenerPorId(Long id) {
		return empleadoRepository.findById(id)
				  .orElseThrow(() ->
				           new RecursoNotFoundException(
				        		   "Empleado no encontrado"));
	}
	
	public Empleado guardar(Empleado empleado) {
		
		Long departamentoId = empleado.getDepartamento().getId();
		
		Departamento departamento = departamentoRepository.findById(departamentoId)
				  .orElseThrow(() -> 
				       new RecursoNotFoundException(
				    		   "Departamento no encontrado"));
		
		empleado.setDepartamento(departamento);
		
		return empleadoRepository.save(empleado);
		
	}
	
	public Empleado actualizar(Long id, Empleado nuevo) {
		
		Empleado empleado = obtenerPorId(id);
		
		empleado.setNombre(nuevo.getNombre());
		empleado.setApellido(nuevo.getApellido());
		empleado.setCorreo(nuevo.getCorreo());
		empleado.setCargo(nuevo.getCargo());
		empleado.setFechaIngreso(nuevo.getFechaIngreso());
		
		Long departamentoId = nuevo.getDepartamento().getId();
		
		Departamento departamento = departamentoRepository.findById(departamentoId)
				.orElseThrow(() ->
				    new RecursoNotFoundException(
				    		"Departamento no encontrado"));
		
		empleado.setDepartamento(departamento);
		
		return empleadoRepository.save(empleado);
		
	}
	
	public void eliminar(Long id) {
		Empleado empleado = obtenerPorId(id);
		empleadoRepository.delete(empleado);
	}
	
	public List<Empleado> listarPorDepartamento(Long departametoId){
		return empleadoRepository.findByDepartamentoId(departametoId);
	}

}
