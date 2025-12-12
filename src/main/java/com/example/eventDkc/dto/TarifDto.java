package com.example.eventDkc.dto;

import java.math.BigDecimal;

public class TarifDto {
	
	private Long id ;
	
	private BigDecimal prix ;
	private Double promo ;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public BigDecimal getPrix() {
		return prix;
	}
	public void setPrix(BigDecimal prix) {
		this.prix = prix;
	}
	public Double getPromo() {
		return promo;
	}
	public void setPromo(Double promo) {
		this.promo = promo;
	}
}
