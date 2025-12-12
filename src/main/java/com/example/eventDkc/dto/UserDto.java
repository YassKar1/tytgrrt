package com.example.eventDkc.dto;

public class UserDto {
	
	private Long id ;
	
	private String nom ;
	private String prenom ; 
	private String email ; 
	private String telephone ;
	private String mdp ;
	
	private LieuDto lieuDto ;
	private RoleDto roleDto ;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public String getMdp() {
		return mdp;
	}
	public void setMdp(String mdp) {
		this.mdp = mdp;
	}
	public LieuDto getLieuDto() {
		return lieuDto;
	}
	public void setLieuDto(LieuDto lieuDto) {
		this.lieuDto = lieuDto;
	}
	public RoleDto getRoleDto() {
		return roleDto;
	}
	public void setRoleDto(RoleDto roleDto) {
		this.roleDto = roleDto;
	}
}