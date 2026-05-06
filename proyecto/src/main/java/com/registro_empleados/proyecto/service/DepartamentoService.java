package com.registro_empleados.proyecto.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.registro_empleados.proyecto.exception.RecursoNotFoundException;
import com.registro_empleados.proyecto.model.copy.Departamento;
import com.registro_empleados.proyecto.repository.DepartamentoRepository;

@Service
public class DepartamentoService {
	
	private final DepartamentoRepository repository;
	
	public DepartamentoService(DepartamentoRepository repository) {
		this.repository = repository;
	}
	
	
	public List<Departamento> listar(){
		return repository.findAll();
	}
	
	
	public Departamento obtenerPorId(Long id) {
		return repository.findById(id)
				   .orElseThrow(() ->
				               new RecursoNotFoundException(
				            		   "Departamento no encontrado"));
	}
	
	
	public Departamento guardado(Departamento departamento) {
		return repository.save(departamento);
	}
	
	
	public Departamento actualizar(Long id, Departamento nuevo) {
		
		Departamento departamento = obtenerPorId(id);
		
		departamento.setNombre(nuevo.getNombre());
		departamento.setDescripcion(nuevo.getDescripcion());
		
		return repository.save(departamento);
		
	}
	
	
	public void eliminar(Long id) {
		Departamento departamento = obtenerPorId(id);
		repository.delete(departamento);
	}

}
