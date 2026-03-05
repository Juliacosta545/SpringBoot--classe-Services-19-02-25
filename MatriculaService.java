package com.projetojpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.controleAcesso.Repository.MatriculaRepository;
import com.projetojpa.entities.MatriculaEntity;

@Service
public class MatriculaService {

	private final matriculaRepository matriculaRepository;

	public MatriculaService (MatriculaRepository matriculaRepository) {
		this.matriculaRepository = matriculaRepository;
	}
	public MatriculaEntity saveMatricula (MatriculaEntity matriculaEntity) {
		return matriculaRepository.save(matriculaEntity);
	}
	
	public MatriculaEntity getMatriculaById(long id) {
		return matriculaRepository.findById(id).orElse(null);	
	}
	 public List<MatriculaEntity> getAllMatriculaEntity() {
		 return matriculaRepository.findAll();
	 }
	 
	 public  MatriculaEntity alteraMatriculaEntity (Long id, MatriculaEntity alteraMatriculaEntity) {
		 Optional<MatriculaEntity> existeMatriculaEntity = matriculaRepository.findById(id);
		 if (existeMatriculaEntity.isPresent()) {
			 alteraMatriculaEntity.setId(id);
			 return matriculaRepository.save(alteraMatriculaEntity);
		 } 
		 else {
			 return null;
		 }
	 }
	 
	 public boolean deleteMatriculaEntity (Long id) {
		 Optional<MatriculaEntity> existeMatriculaEntity = matriculaRepository.findById(id);
		 if (existeMatriculaEntity.isPresent()) {
			 matriculaRepository.deleteById(id);
			 return true;
		 } else {
			 return false;
		 }
	 }
}

