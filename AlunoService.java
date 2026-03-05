package com.projetojpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.controleAcesso.Repository.AlunoRepository;
import com.projetojpa.entities.AlunoEntity;

@Service
public class AlunoService {

	private final AlunoRepository alunoRepository;

	public AlunoService (AlunoRepository alunoRepository) {
		this.alunoRepository = alunoRepository;
	}
	public AlunoEntity saveAluno (AlunoEntity alunoEntity) {
		return alunoRepository.save(alunoEntity);
	}
	
	public AlunoEntity getAlunoById(long id) {
		return alunoRepository.findById(id).orElse(null);	
	}
	 public List<AlunoEntity> getAllAlunoEntity() {
		 return alunoRepository.findAll();
	 }
	 
	 public  AlunoEntity alteraAlunoEntity (Long id, AlunoEntity alteraAlunoEntity) {
		 Optional<AlunoEntity> existeAlunoEntity = alunoRepository.findById(id);
		 if (existeAlunoEntity.isPresent()) {
			 alteraAlunoEntity.setId(id);// ver na classe entity se foi criado o get e set ...
			 return alunoRepository.save(alteraAlunoEntity);
		 } 
		 else {
			 return null;
		 }
	 }
	 
	 public boolean deleteAlunoEntity (Long id) {
		 Optional<AlunoEntity> existeAlunoEntity = alunoRepository.findById(id);
		 if (existeAlunoEntity.isPresent()) {
			 alunoRepository.deleteById(id);
			 return true;
		 } else {
			 return false;
		 }
	 }
}

