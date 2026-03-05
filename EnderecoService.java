package com.projetojpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.controleAcesso.Repository.EnderecoRepository;
import com.projetojpa.entities.EnderecoEntity;

@Service
public class EnderecoService {

	private final EnderecoRepository enderecoRepository;

	public EnderecoService (EnderecoRepository enderecoRepository) {
		this.enderecoRepository = enderecoRepository;
	}
	public EnderecoEntity saveCursoEntity (EnderecoEntity EnderecoEntity) {
		return enderecoRepository.save(EnderecoEntity);
	}
	
	public EnderecoEntity getCursoById(long id) {
		return enderecoRepository.findById(id).orElse(null);	
	}
	 public List<EnderecoEntity> getAllEnderecoEntity() {
		 return enderecoRepository.findAll();
	 }
	 
	 public  EnderecoEntity alteraEnderecoEntity (Long id, EnderecoEntity alteraEnderecoEntity) {
		 Optional<EnderecoEntity> existeEnderecoEntity = enderecoRepository.findById(id);
		 if (existeEnderecoEntity.isPresent()) {
			 alteraEnderecoEntity.setId(id);
			 return enderecoRepository.save(alteraEnderecoEntity);
		 } 
		 else {
			 return null;
		 }
	 }
	 
	 public boolean deleteEnderecoEntity (Long id) {
		 Optional<EnderecoEntity> existeEnderecoEntity = enderecoRepository.findById(id);
		 if (existeEnderecoEntity.isPresent()) {
			 enderecoRepository.deleteById(id);
			 return true;
		 } else {
			 return false;
		 }
	 }
}

