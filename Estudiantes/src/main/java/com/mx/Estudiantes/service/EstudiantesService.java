package com.mx.Estudiantes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mx.Estudiantes.dao.IEstudiantes;
import com.mx.Estudiantes.dominio.Estudiantes;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EstudiantesService {
	
	
	private final IEstudiantes dao;
	//listar 
	//guardar
	//buscar
	
	//sino existe el estudiante --guardar y buscar
	
	//listar
	public List<Estudiantes> listar(){
		return dao.findAll();
	}
	//guardar
	public Estudiantes guardar(Estudiantes e) {
		for(Estudiantes est : dao.findAll()) {
			if(est.getNombre().equalsIgnoreCase(e.getNombre())) {
				throw new RuntimeException("el estudiante ya existe");
			}
	}
			return dao.save(e);
		
	}

	//buscar 
	public Estudiantes buscar(int id) {
	return dao.findById(id)
				.orElseThrow(() ->
					new RuntimeException("no se econtro el alumno con ese id" +id));
		
	}

}
