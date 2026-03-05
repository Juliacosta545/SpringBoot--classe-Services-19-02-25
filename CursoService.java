package com.projetojpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.controleAcesso.Repository.CursoRepository;
import com.projetojpa.entities.CursoEntity;

@Service
public class CursoService {

	private final CursoRepository cursoRepository;

	public CursoService(CursoRepository cursoRepository) {
		this.cursoRepository = cursoRepository;
	}
	public CursoEntity saveCursoEntity (CursoEntity CursoEntity) {
		return cursoRepository.save(CursoEntity);
	}
	
	public CursoEntity getCursoById(long id) {
		return cursoRepository.findById(id).orElse(null);	
	}
	 public List<CursoEntity> getAllCursoEntity() {
		 return cursoRepository.findAll();
	 }
	 
	 public  CursoEntity alteraCursoEntity (Long id, CursoEntity alteraCursoEntity) {
		 Optional<CursoEntity> existeCursoEntity = cursoRepository.findById(id);
		 if (existeCursoEntity.isPresent()) {
			 alteraCursoEntity.setId(id);
			 return cursoRepository.save(alteraCursoEntity);
		 } 
		 else {
			 return null;
		 }
	 }
	 
	 public boolean deleteCursoEntity (Long id) {
		 Optional<CursoEntity> existeCursoEntity = cursoRepository.findById(id);
		 if (existeCursoEntity.isPresent()) {
			 cursoRepository.deleteById(id);
			 return true;
		 } else {
			 return false;
		 }
	 }
}

