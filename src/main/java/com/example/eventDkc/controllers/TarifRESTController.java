package com.example.eventDkc.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.eventDkc.dto.TarifDto;
import com.example.eventDkc.services.TarifService;

@RestController
@RequestMapping("/api/tarif")
@CrossOrigin
public class TarifRESTController {
	@Autowired
	TarifService tarifService ;
	
	@RequestMapping(method = RequestMethod.GET)
	public List<TarifDto> getAllTarif() {
		return tarifService.getAllTarif();
	}
	
	@RequestMapping(value="/{id}",method = RequestMethod.GET) 
	public TarifDto getTarifById(@PathVariable("id") Long id) { 
		return tarifService.getTarif(id); 
		} 
	
	@RequestMapping(method = RequestMethod.POST) 
	public TarifDto createTarif(@RequestBody TarifDto tarif) { 
		return tarifService.saveTarif(tarif); 
		} 
	
	@RequestMapping(method = RequestMethod.PUT) 
	public TarifDto updateTarif(@RequestBody TarifDto tarif) { 
		return tarifService.updateTarif(tarif); 
		}
	
	@RequestMapping(value="/{id}",method = RequestMethod.DELETE) 
	public void deleteTarif(@PathVariable("id") Long id) { 
	tarifService.deleteTarifById(id); 
	}

}
