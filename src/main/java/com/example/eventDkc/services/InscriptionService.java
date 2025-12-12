package com.example.eventDkc.services;

import java.util.List;

import com.example.eventDkc.dto.InscriptionDto;
import com.example.eventDkc.entities.Inscription;



public interface InscriptionService {
	
	InscriptionDto saveInscription(InscriptionDto inscription); 
	InscriptionDto updateInscription(InscriptionDto inscription); 
	void deleteInscription(InscriptionDto inscription); 
	void deleteInscriptionById(Long id); 
	InscriptionDto getInscription(Long id); 
	List<InscriptionDto> getAllInscription();
	InscriptionDto convertEntityToDto (Inscription inscription);
	Inscription convertDtoToEntity(InscriptionDto inscriptionDto);

}
