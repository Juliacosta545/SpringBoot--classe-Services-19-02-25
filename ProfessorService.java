package com.projetojpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.controleAcesso.Repository.ProfessorRepository;
import com.projetojpa.entities.ProfessorEntity;

@Service
public class ProfessorService {

	private final ProfessorRepository professorRepository;

	public ProfessorService (ProfessorRepository professorRepository) {
		this.professorRepository = professorRepository;
	}
	public ProfessorEntity saveProfessor (ProfessorEntity professorEntity) {
		return professorRepository.save(professorEntity);
	}
	
	public ProfessorEntity getProfessorById(long id) {
		return professorRepository.findById(id).orElse(null);	
	}
	 public List<ProfessorEntity> getAllProfessorEntity() {
		 return professorRepository.findAll();
	 }
	 
	 public  ProfessorEntity alteraProfessorEntity (Long id, ProfessorEntity alteraProfessorEntity) {
		 Optional<ProfessorEntity> existeProfessorEntity = professorRepository.findById(id);
		 if (existeProfessorEntity.isPresent()) {
			 alteraProfessorEntity.setId(id);
			 return professorRepository.save(alteraProfessorEntity);
		 } 
		 else {
			 return null;
		 }
	 }
	 
	 public boolean deleteAlunoEntity (Long id) {
		 Optional<ProfessorEntity> existeProfessorEntity = professorRepository.findById(id);
		 if (existeProfessorEntity.isPresent()) {
			 professorRepository.deleteById(id);
			 return true;
		 } else {
			 return false;
		 }
	 }
}

