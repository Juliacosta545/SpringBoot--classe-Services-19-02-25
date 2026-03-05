package com.projetojpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.controleAcesso.Repository.DisciplinaRepository;
import com.projetojpa.entities.DisciplinaEntity;

@Service
public class DisciplinaService {

	private final DisciplinaRepository disciplinaRepository;

	public DisciplinaService (DisciplinaRepository disciplinaRepository) {
		this.disciplinaRepository = disciplinaRepository;
	}
	public DisciplinaEntity saveCursoEntity (DisciplinaEntity DisciplinaEntity) {
		return disciplinaRepository.save(DisciplinaEntity);
	}
	
	public DisciplinaEntity getCursoById(long id) {
		return disciplinaRepository.findById(id).orElse(null);	
	}
	 public List<DisciplinaEntity> getAllDisciplinaEntity() {
		 return disciplinaRepository.findAll();
	 }
	 
	 public  DisciplinaEntity alteraDisciplinaEntity (Long id, DisciplinaEntity alteraDisciplinaEntity) {
		 Optional<DisciplinaEntity> existeDisciplinaEntity = disciplinaRepository.findById(id);
		 if (existeDisciplinaEntity.isPresent()) {
			 alteraDisciplinaEntity.setId(id);
			 return disciplinaRepository.save(alteraDisciplinaEntity);
		 } 
		 else {
			 return null;
		 }
	 }
	 
	 public boolean deleteDisciplinaEntity (Long id) {
		 Optional<DisciplinaEntity> existeDisciplinaEntity = disciplinaRepository.findById(id);
		 if (existeDisciplinaEntity.isPresent()) {
			 disciplinaRepository.deleteById(id);
			 return true;
		 } else {
			 return false;
		 }
	 }
}

