package com.example.eventDkc.dto;

import java.time.LocalDateTime;

public class InscriptionDto {
	
	private Long id ;
	
	private LocalDateTime dateInscription ;
	private LocalDateTime dateAnnulation ;
	private boolean statut ;
	
	private UserDto userDto ;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public LocalDateTime getDateInscription() {
		return dateInscription;
	}
	public void setDateInscription(LocalDateTime dateInscription) {
		this.dateInscription = dateInscription;
	}
	public LocalDateTime getDateAnnulation() {
		return dateAnnulation;
	}
	public void setDateAnnulation(LocalDateTime dateAnnulation) {
		this.dateAnnulation = dateAnnulation;
	}
	public boolean isStatut() {
		return statut;
	}
	public void setStatut(boolean statut) {
		this.statut = statut;
	}
	public UserDto getUserDto() {
		return userDto;
	}
	public void setUserDto(UserDto userDto) {
		this.userDto = userDto;
	}
}
