package com.registro_empleados.proyecto.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.registro_empleados.proyecto.model.copy.Empleado;
import com.registro_empleados.proyecto.service.EmpleadoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
	
	private final EmpleadoService service;
	
	public EmpleadoController(EmpleadoService service) {
		this.service = service;
	}
	
	@GetMapping({"/{id}"})
	public Empleado obtener(@PathVariable Long id) {
		return service.obtenerPorId(id);
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Empleado guardar(
			@Valid @RequestBody Empleado empleado) {
		
		return service.guardar(empleado);
		
	}
	
	@PostMapping("/{id}")
	public Empleado actualizar(
			@PathVariable Long id,
			@Valid @RequestBody Empleado empleado) {
		
		return service.actualizar(id, empleado);
		
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void eliminar(@PathVariable Long id) {
		service.eliminar(id);
	}
	

	@GetMapping("/departamento/{departamentoId}")
	public List<Empleado> listarPorDepartamento(
			@PathVariable Long departamentoId) {
		
		return service.listarPorDepartamento(departamentoId);
		
	}
	
}
