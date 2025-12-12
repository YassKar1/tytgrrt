package com.example.eventDkc.services;

import java.util.List;

import com.example.eventDkc.dto.TarifDto;
import com.example.eventDkc.entities.Tarif;

public interface TarifService {
	
	TarifDto saveTarif(TarifDto tarif); 
	TarifDto updateTarif(TarifDto tarif); 
	void deleteTarif(TarifDto tarif); 
	void deleteTarifById(Long id); 
	TarifDto getTarif(Long id); 
	List<TarifDto> getAllTarif();
	TarifDto convertEntityToDto (Tarif tarif);
	Tarif convertDtoToEntity(TarifDto tarifDto);

}
