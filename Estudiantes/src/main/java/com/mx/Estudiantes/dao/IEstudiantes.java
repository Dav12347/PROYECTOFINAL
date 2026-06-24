package com.mx.Estudiantes.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Estudiantes.dominio.Estudiantes;

public interface IEstudiantes extends JpaRepository<Estudiantes, Integer> {
	
	
	

}
