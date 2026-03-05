package com.projetojpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.controleAcesso.Repository.TurmaRepository;
import com.projetojpa.entities.TurmaEntity;

@Service
public class TurmaService {

	private final TurmaRepository turmaRepository;

	public TurmaService (TurmaRepository turmaRepository) {
		this.turmaRepository = turmaRepository;
	}
	public TurmaEntity saveAluno (TurmaEntity turmaEntity) {
		return turmaRepository.save(turmaEntity);
	}
	
	public TurmaEntity getTurmaById(long id) {
		return turmaRepository.findById(id).orElse(null);	
	}
	 public List<TurmaEntity> getAllTurmaEntity() {
		 return turmaRepository.findAll();
	 }
	 
	 public  TurmaEntity alteraTurmaEntity (Long id, TurmaEntity alteraTurmaEntity) {
		 Optional<TurmaEntity> existeTurmaEntity = turmaRepository.findById(id);
		 if (existeTurmaEntity.isPresent()) {
			 alteraTurmaEntity.setId(id);
			 return turmaRepository.save(alteraTurmaEntity);
		 } 
		 else {
			 return null;
		 }
	 }
	 
	 public boolean deleteTurmaEntity (Long id) {
		 Optional<TurmaEntity> existeTurmaEntity = turmaRepository.findById(id);
		 if (existeTurmaEntity.isPresent()) {
			 turmaRepository.deleteById(id);
			 return true;
		 } else {
			 return false;
		 }
	 }
}

