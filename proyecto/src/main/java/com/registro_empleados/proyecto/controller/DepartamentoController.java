package com.registro_empleados.proyecto.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.registro_empleados.proyecto.model.copy.Departamento;
import com.registro_empleados.proyecto.service.DepartamentoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/departamentos")
public class DepartamentoController {
	
	private final DepartamentoService service;
	
	public DepartamentoController(DepartamentoService service) {
		this.service = service;
	}
	
	@GetMapping
	public List<Departamento> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Departamento obtener(@PathVariable Long id) {
		return service.obtenerPorId(id);
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Departamento guardar(
			@Valid @RequestBody Departamento departamento) {
		
		return service.guardado(departamento);
		
	}
	
	@PutMapping("/{id}")
	public Departamento actualizar(
			@PathVariable Long id,
			@Valid @RequestBody Departamento departamento) {
		
		return service.actualizar(id, departamento);
		
	}

	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void eliminar(@PathVariable Long id) {
		service.eliminar(id);
	}
}
