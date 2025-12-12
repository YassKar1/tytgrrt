package com.example.eventDkc.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.eventDkc.dto.TarifDto;
import com.example.eventDkc.entities.Tarif;
import com.example.eventDkc.repositories.TarifRepository;

@Service
public class TarifServiceImpl implements TarifService {
	
	@Autowired
	ModelMapper modelMapper ;
	
	@Autowired
	TarifRepository tarifRepository ;

	@Override
	public TarifDto saveTarif(TarifDto tarif) {
		// TODO Auto-generated method stub
		return this.convertEntityToDto(tarifRepository.save(this.convertDtoToEntity(tarif))) ;
	}

	@Override
	public TarifDto updateTarif(TarifDto tarif) {
		// TODO Auto-generated method stub
		return this.convertEntityToDto(tarifRepository.save(this.convertDtoToEntity(tarif))) ;
	}

	@Override
	public void deleteTarif(TarifDto tarif) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteTarifById(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public TarifDto getTarif(Long id) {
		// TODO Auto-generated method stub
		return convertEntityToDto(tarifRepository.findById(id).get());
	}

	@Override
	public List<TarifDto> getAllTarif() {
		// TODO Auto-generated method stub
		return tarifRepository.findAll().stream()
		.map(this::convertEntityToDto)
		.collect(Collectors.toList());
	}

	@Override
	public TarifDto convertEntityToDto(Tarif tarif) {
		// TODO Auto-generated method stub
		TarifDto tarifDto = modelMapper.map(tarif, TarifDto.class);
		return tarifDto;
	}

	@Override
	public Tarif convertDtoToEntity(TarifDto tarifDto) {
		// TODO Auto-generated method stub
		Tarif tarif = new Tarif();
		tarif = modelMapper.map(tarifDto, Tarif.class);
		return tarif;
	}

}