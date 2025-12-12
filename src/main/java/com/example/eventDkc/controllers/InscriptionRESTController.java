package com.example.eventDkc.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.eventDkc.dto.InscriptionDto;
import com.example.eventDkc.services.InscriptionService;

@RestController
@RequestMapping("/api/inscription")
@CrossOrigin
public class InscriptionRESTController {
	@Autowired
	InscriptionService inscriptionService;
	
	@RequestMapping(method = RequestMethod.GET)
	public List<InscriptionDto> getAllInscription() {
		return inscriptionService.getAllInscription();
	}
	
	@RequestMapping(value="/{id}",method = RequestMethod.GET) 
	public InscriptionDto getInscriptionById(@PathVariable("id") Long id) { 
		return inscriptionService.getInscription(id); 
		} 
	
	@RequestMapping(method = RequestMethod.POST) 
	public InscriptionDto createInscription(@RequestBody InscriptionDto inscription) { 
		return inscriptionService.saveInscription(inscription); 
		} 
	
	@RequestMapping(method = RequestMethod.PUT) 
	public InscriptionDto updateInscription(@RequestBody InscriptionDto inscription) { 
		return inscriptionService.updateInscription(inscription); 
		}
	
	@RequestMapping(value="/{id}",method = RequestMethod.DELETE) 
	public void deleteInscription(@PathVariable("id") Long id) { 
	inscriptionService.deleteInscriptionById(id); 
	}

}
