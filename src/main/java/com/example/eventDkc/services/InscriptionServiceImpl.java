package com.example.eventDkc.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.eventDkc.dto.InscriptionDto;
import com.example.eventDkc.entities.Inscription;
import com.example.eventDkc.repositories.InscriptionRepository;

@Service
public class InscriptionServiceImpl implements InscriptionService {
	
	@Autowired
	ModelMapper modelMapper ;
	
	@Autowired
	InscriptionRepository inscriptionRepository ;

	@Override
	public InscriptionDto saveInscription(InscriptionDto inscription) {
		// TODO Auto-generated method stub
		return this.convertEntityToDto(inscriptionRepository.save(this.convertDtoToEntity(inscription)));
	}

	@Override
	public InscriptionDto updateInscription(InscriptionDto inscription) {
		// TODO Auto-generated method stub
		return this.convertEntityToDto(inscriptionRepository.save(this.convertDtoToEntity(inscription)));
	}

	@Override
	public void deleteInscription(InscriptionDto inscription) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteInscriptionById(Long id) {
		// TODO Auto-generated method stub
		inscriptionRepository.deleteById(id);
	}

	@Override
	public InscriptionDto getInscription(Long id) {
		// TODO Auto-generated method stub
		return convertEntityToDto(inscriptionRepository.findById(id).get());
	}

	@Override
	public List<InscriptionDto> getAllInscription() {
		// TODO Auto-generated method stub
		return inscriptionRepository.findAll().stream()
				.map(this::convertEntityToDto)
				.collect(Collectors.toList());
	}

	@Override
	public InscriptionDto convertEntityToDto(Inscription inscription) {
		// TODO Auto-generated method stub
		InscriptionDto inscriptionDto = modelMapper.map(inscription, InscriptionDto.class);
		return inscriptionDto;
	}

	@Override
	public Inscription convertDtoToEntity(InscriptionDto inscriptionDto) {
		// TODO Auto-generated method stub
		Inscription inscription = new Inscription();
		inscription = modelMapper.map(inscriptionDto, Inscription.class);
		
		return inscription;
	}
}
