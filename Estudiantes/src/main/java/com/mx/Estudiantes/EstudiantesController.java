package com.mx.Estudiantes;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Estudiantes.dominio.Estudiantes;
import com.mx.Estudiantes.service.EstudiantesService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("estudiantes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class EstudiantesController {
	 
	//inyeccion 
	private final EstudiantesService service;
	
	//listar
	@GetMapping
	public List<Estudiantes> listar(){
		return service.listar();
	}

	@GetMapping("/{id}")
		public Estudiantes buscar(@PathVariable int id) {
		return service.buscar(id);
	}
	
	@PostMapping
	public Estudiantes guardar(@RequestBody Estudiantes e) {
		return service.guardar(e);
		
	}

}
