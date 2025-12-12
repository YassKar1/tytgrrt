package com.example.eventDkc.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.eventDkc.dto.EvenementDto;
import com.example.eventDkc.entities.Evenement;
import com.example.eventDkc.repositories.EvenementRepository;

@Service
public class EvenementServiceImpl implements EvenementService {
	
	@Autowired
	ModelMapper modelMapper ;
	
	@Autowired
	EvenementRepository evenementRepository ;

	@Override
	public EvenementDto saveEvenement(EvenementDto evenement) {
		// TODO Auto-generated method stub
		return this.convertEntityToDto(evenementRepository.save(this.convertDtoToEntity(evenement)));
	}

	@Override
	public EvenementDto updateEvenement(EvenementDto evenement) {
		// TODO Auto-generated method stub
		return this.convertEntityToDto(evenementRepository.save(this.convertDtoToEntity(evenement)));
	}

	@Override
	public void deleteEvenement(EvenementDto evenement) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteEvenementById(Long id) {
		// TODO Auto-generated method stub
		evenementRepository.deleteById(id);
	}

	@Override
	public EvenementDto getEvenement(Long id) {
		// TODO Auto-generated method stub
		return convertEntityToDto(evenementRepository.findById(id).get());
	}

	@Override
	public List<EvenementDto> getAllEvenement() {
		// TODO Auto-generated method stub
		return evenementRepository.findAll().stream()
				.map(this::convertEntityToDto)
				.collect(Collectors.toList());
	}

	@Override
	public EvenementDto convertEntityToDto(Evenement evenement) {
		// TODO Auto-generated method stub
		EvenementDto evenementDto = modelMapper.map(evenement, EvenementDto.class);
		return evenementDto;
	}

	@Override
	public Evenement convertDtoToEntity(EvenementDto evenementDto) {
		// TODO Auto-generated method stub
		Evenement evenement = new Evenement();
		evenement = modelMapper.map(evenementDto, Evenement.class);
		
		return evenement;
	}
}
